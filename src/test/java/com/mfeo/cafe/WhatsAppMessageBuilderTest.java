package com.mfeo.cafe;

import com.mfeo.cafe.dto.CartItemDTO;
import com.mfeo.cafe.dto.OrderReviewDTO;
import com.mfeo.cafe.util.PriceFormatter;
import com.mfeo.cafe.util.WhatsAppMessageBuilder;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WhatsAppMessageBuilderTest {

    @Test
    void formatsPricesCleanlyInInr() {
        assertThat(PriceFormatter.formatInr(new BigDecimal("29.00"))).isEqualTo("₹29");
        assertThat(PriceFormatter.formatInr(new BigDecimal("58.00"))).isEqualTo("₹58");
        assertThat(PriceFormatter.formatInr(new BigDecimal("58.50"))).isEqualTo("₹58.50");
    }

    @Test
    void buildsExactWhatsAppMessageAndEncodedUrl() {
        List<CartItemDTO> items = List.of(
                new CartItemDTO(1L, "Aloo Paratha", "BREAD & PARATHA",
                        new BigDecimal("29.00"), 2, new BigDecimal("58.00"), "₹29", "₹58"),
                new CartItemDTO(2L, "Plain Maggi", "MAGGI",
                        new BigDecimal("49.00"), 1, new BigDecimal("49.00"), "₹49", "₹49"),
                new CartItemDTO(3L, "Cold Coffee", "JUICE & SHAKE",
                        new BigDecimal("79.00"), 1, new BigDecimal("79.00"), "₹79", "₹79")
        );

        OrderReviewDTO review = new OrderReviewDTO(
                "Aarav Sharma",
                "9876543210",
                "aarav@example.com",
                items,
                4,
                new BigDecimal("186.00"),
                "₹186"
        );

        String message = WhatsAppMessageBuilder.buildOrderMessage(review, "MFEO Cafe & Restaurant");

        assertThat(message).contains("Hello MFEO Cafe & Restaurant!");
        assertThat(message).contains("Customer Name: Aarav Sharma");
        assertThat(message).contains("Mobile Number: 9876543210");
        assertThat(message).contains("1. Aloo Paratha x 2 = ₹58");
        assertThat(message).contains("2. Plain Maggi x 1 = ₹49");
        assertThat(message).contains("3. Cold Coffee x 1 = ₹79");
        assertThat(message).contains("Total Items: 4");
        assertThat(message).contains("Grand Total: ₹186");

        String redirectUrl = WhatsAppMessageBuilder.buildWhatsAppRedirectUrl("https://wa.me/917869547106", message);
        assertThat(redirectUrl).startsWith("https://wa.me/917869547106?text=");
        assertThat(redirectUrl).contains("Customer%20Name%3A%20Aarav%20Sharma");
        assertThat(redirectUrl).doesNotContain(" ");
    }
}
