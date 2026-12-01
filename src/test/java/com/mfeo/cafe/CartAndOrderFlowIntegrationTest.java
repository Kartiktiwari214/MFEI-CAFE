package com.mfeo.cafe;

import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.repository.FoodRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CartAndOrderFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FoodRepository foodRepository;

    @Test
    void unauthenticatedAddToCartRedirectsToLoginAndAddsItemAfterRegisterOrLogin() throws Exception {
        Food alooParatha = foodRepository.findAllAvailableWithCategory().stream()
                .filter(f -> "Aloo Paratha".equals(f.getName()))
                .findFirst()
                .orElseThrow();

        Food plainMaggi = foodRepository.findAllAvailableWithCategory().stream()
                .filter(f -> "Plain Maggi".equals(f.getName()))
                .findFirst()
                .orElseThrow();

        // 1. Guest clicks Add to Cart -> redirected to login with pending item saved in session
        MvcResult unauthResult = mockMvc.perform(post("/cart/add")
                        .with(csrf())
                        .param("foodId", String.valueOf(alooParatha.getId()))
                        .param("quantity", "1")
                        .param("returnUrl", "/menu#category-bread-paratha"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?cartPending=true"))
                .andReturn();

        MockHttpSession session = (MockHttpSession) unauthResult.getRequest().getSession(false);
        assertThat(session).isNotNull();

        // 2. User registers -> auto-authenticated, pending item added to cart, redirected back to menu
        mockMvc.perform(post("/register")
                        .session(session)
                        .with(csrf())
                        .param("fullName", "Rohan Verma")
                        .param("mobileNumber", "9893012345")
                        .param("email", "rohan@example.com")
                        .param("password", "mfeo1234")
                        .param("confirmPassword", "mfeo1234"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/menu#category-bread-paratha"));

        // 3. Add another item directly while logged in
        mockMvc.perform(post("/cart/add")
                        .session(session)
                        .with(csrf())
                        .param("foodId", String.valueOf(plainMaggi.getId()))
                        .param("quantity", "1")
                        .param("returnUrl", "/menu"))
                .andExpect(status().is3xxRedirection());

        // 4. Update Aloo Paratha quantity to 2 (2 * 29 = 58; plus Maggi 49 = 107)
        mockMvc.perform(post("/cart/update")
                        .session(session)
                        .with(csrf())
                        .param("foodId", String.valueOf(alooParatha.getId()))
                        .param("quantity", "2"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));

        mockMvc.perform(get("/cart").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Aloo Paratha")))
                .andExpect(content().string(containsString("Plain Maggi")))
                .andExpect(content().string(containsString("₹107")));

        // 5. Order review displays customer name, mobile, item breakdown, and grand total
        mockMvc.perform(get("/order-review").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("YOUR ORDER SUMMARY")))
                .andExpect(content().string(containsString("Rohan Verma")))
                .andExpect(content().string(containsString("9893012345")))
                .andExpect(content().string(containsString("₹58")))
                .andExpect(content().string(containsString("₹107")))
                .andExpect(content().string(containsString("Place Order on WhatsApp")));

        // 6. Final WhatsApp redirect builds encoded https://wa.me/917869547106?text=...
        MvcResult waResult = mockMvc.perform(post("/order/whatsapp")
                        .session(session)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andReturn();

        String waUrl = waResult.getResponse().getRedirectedUrl();
        assertThat(waUrl).startsWith("https://wa.me/917869547106?text=");
        assertThat(waUrl).contains("Aloo%20Paratha%20x%202");
        assertThat(waUrl).contains("Grand%20Total");

        // 7. Remove item and verify empty cart page renders gracefully
        mockMvc.perform(post("/cart/remove")
                        .session(session)
                        .with(csrf())
                        .param("foodId", String.valueOf(plainMaggi.getId())))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));

        mockMvc.perform(post("/cart/clear")
                        .session(session)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));

        mockMvc.perform(get("/cart").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Your Cart Is Empty")));

        // 8. Logout & login via mobile number with Remember-Me
        mockMvc.perform(post("/logout").session(session).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout=true"));

        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("username", "9893012345")
                        .param("password", "mfeo1234")
                        .param("remember-me", "on"))
                .andExpect(status().is3xxRedirection())
                .andExpect(cookie().exists("mfeo-remember-me"));

        // 9. Wrong password fails cleanly
        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("username", "rohan@example.com")
                        .param("password", "wrongpass"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error=true"));
    }
}
