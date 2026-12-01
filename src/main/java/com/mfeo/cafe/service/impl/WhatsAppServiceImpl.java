package com.mfeo.cafe.service.impl;

import com.mfeo.cafe.config.RestaurantProperties;
import com.mfeo.cafe.dto.OrderReviewDTO;
import com.mfeo.cafe.dto.WhatsAppOrderDTO;
import com.mfeo.cafe.service.WhatsAppService;
import com.mfeo.cafe.util.WhatsAppMessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppServiceImpl implements WhatsAppService {

    private final RestaurantProperties restaurantProperties;

    public WhatsAppServiceImpl(RestaurantProperties restaurantProperties) {
        this.restaurantProperties = restaurantProperties;
    }

    @Override
    public WhatsAppOrderDTO createWhatsAppOrder(OrderReviewDTO orderReview) {
        String message = WhatsAppMessageBuilder.buildOrderMessage(orderReview, restaurantProperties.getName());
        String redirectUrl = WhatsAppMessageBuilder.buildWhatsAppRedirectUrl(
                restaurantProperties.getWhatsappChatUrl(),
                message
        );
        return new WhatsAppOrderDTO(message, redirectUrl, restaurantProperties.getWhatsappDisplay());
    }
}
