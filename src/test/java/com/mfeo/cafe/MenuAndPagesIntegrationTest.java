package com.mfeo.cafe;

import com.mfeo.cafe.entity.Category;
import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.repository.CategoryRepository;
import com.mfeo.cafe.repository.FoodRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MenuAndPagesIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Test
    void all15CategoriesAndAll111PureVegItemsAreSeededWithImages() {
        List<Category> categories = categoryRepository.findAllByOrderByDisplayOrderAscIdAsc();
        List<Food> foods = foodRepository.findAllAvailableWithCategory();

        assertThat(categories).hasSize(15);
        assertThat(foods).hasSize(111);
        assertThat(foods).allSatisfy(food -> {
            assertThat(food.isVegetarian()).isTrue();
            assertThat(food.getPrice()).isGreaterThan(BigDecimal.ZERO);
            assertThat(food.getImageUrl()).isNotBlank();
            assertThat(food.getFallbackImageUrl()).isEqualTo("/images/food/veg-fallback.svg");
        });
    }

    @Test
    void homeMenuAndContactPagesRenderProperly() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("MFEO Cafe &amp; Restaurant")))
                .andExpect(content().string(containsString("Aloo Paratha")))
                .andExpect(content().string(containsString("MFEO Special Pizza")))
                .andExpect(content().string(containsString("+91 7869547106")))
                .andExpect(content().string(containsString("https://maps.app.goo.gl/ATjTdMhnTJV5g9yq7")))
                .andExpect(content().string(containsString("889949293")))
                .andExpect(content().string(containsString("Unverified Contact Number")));

        mockMvc.perform(get("/menu"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("BREAD &amp; PARATHA")))
                .andExpect(content().string(containsString("COMBO &amp; THALI")))
                .andExpect(content().string(containsString("SANDWICH")));

        mockMvc.perform(get("/menu").param("category", "pizza"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Paneer Cheese Pizza")));

        mockMvc.perform(get("/menu").param("q", "Maggi"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("MFEO Special Maggi")));

        mockMvc.perform(get("/contact"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Opposite to SVVV")))
                .andExpect(content().string(containsString("Unverified Contact Number")));
    }
}
