package com.mfeo.cafe.service;

import com.mfeo.cafe.dto.OrderReviewDTO;
import com.mfeo.cafe.dto.WhatsAppOrderDTO;

public interface WhatsAppService {

    WhatsAppOrderDTO createWhatsAppOrder(OrderReviewDTO orderReview);
}
