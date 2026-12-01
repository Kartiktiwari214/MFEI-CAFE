package com.mfeo.cafe.util;

import com.mfeo.cafe.dto.CartItemDTO;
import com.mfeo.cafe.dto.OrderReviewDTO;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public final class WhatsAppMessageBuilder {

    private WhatsAppMessageBuilder() {
    }

    public static String buildOrderMessage(OrderReviewDTO orderReview, String restaurantName) {
        if (orderReview == null || orderReview.getItems() == null || orderReview.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cannot build a WhatsApp message for an empty order.");
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Hello ").append(restaurantName).append("!\n\n");
        sb.append("I would like to place an order.\n\n");
        sb.append("Customer Name: ").append(orderReview.getCustomerName()).append('\n');
        sb.append("Mobile Number: ").append(orderReview.getCustomerMobile()).append("\n\n");
        sb.append("ORDER DETAILS:\n\n");

        int index = 1;
        for (CartItemDTO item : orderReview.getItems()) {
            sb.append(index++)
                    .append(". ")
                    .append(item.getFoodName())
                    .append(" x ")
                    .append(item.getQuantity())
                    .append(" = ")
                    .append(PriceFormatter.formatInr(item.getSubtotal()))
                    .append('\n');
        }

        sb.append("\nTotal Items: ").append(orderReview.getTotalItems()).append("\n\n");
        sb.append("Grand Total: ").append(PriceFormatter.formatInr(orderReview.getGrandTotal())).append("\n\n");
        sb.append("Please prepare my order.\n\n");
        sb.append("Thank you!");
        return sb.toString();
    }

    public static String buildWhatsAppRedirectUrl(String baseChatUrl, String message) {
        String encodedMessage = URLEncoder.encode(message, StandardCharsets.UTF_8).replace("+", "%20");
        return baseChatUrl + "?text=" + encodedMessage;
    }
}
