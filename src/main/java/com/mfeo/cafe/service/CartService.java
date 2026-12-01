package com.mfeo.cafe.service;

import com.mfeo.cafe.dto.CartItemDTO;
import com.mfeo.cafe.dto.OrderReviewDTO;
import com.mfeo.cafe.entity.User;
import jakarta.servlet.http.HttpSession;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CartService {

    CartItemDTO addItem(HttpSession session, Long foodId, int quantity);

    void updateQuantity(HttpSession session, Long foodId, int quantity);

    void removeItem(HttpSession session, Long foodId);

    void clearCart(HttpSession session);

    List<CartItemDTO> getCartItems(HttpSession session);

    int getTotalItemCount(HttpSession session);

    BigDecimal getGrandTotal(HttpSession session);

    boolean isEmpty(HttpSession session);

    OrderReviewDTO buildOrderReview(HttpSession session, User customer);

    void savePendingCartItem(HttpSession session, Long foodId, int quantity, String returnUrl);

    Optional<String> applyPendingCartItemIfPresent(HttpSession session);

    String consumePendingReturnUrl(HttpSession session);
}
