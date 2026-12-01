package com.mfeo.cafe.service.impl;

import com.mfeo.cafe.dto.CartItemDTO;
import com.mfeo.cafe.dto.OrderReviewDTO;
import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.entity.User;
import com.mfeo.cafe.exception.ResourceNotFoundException;
import com.mfeo.cafe.repository.FoodRepository;
import com.mfeo.cafe.service.CartService;
import com.mfeo.cafe.util.PriceFormatter;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

@Service
public class CartServiceImpl implements CartService {

    public static final String SESSION_CART_KEY = "MFEO_CART_ITEMS";
    public static final String PENDING_FOOD_ID_KEY = "MFEO_PENDING_CART_FOOD_ID";
    public static final String PENDING_QUANTITY_KEY = "MFEO_PENDING_CART_QTY";
    public static final String PENDING_RETURN_URL_KEY = "MFEO_PENDING_RETURN_URL";
    private static final int MAX_ITEM_QUANTITY = 99;

    private final FoodRepository foodRepository;

    public CartServiceImpl(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public CartItemDTO addItem(HttpSession session, Long foodId, int quantity) {
        if (foodId == null) {
            throw new IllegalArgumentException("Food ID is required.");
        }
        int safeQty = Math.max(1, Math.min(quantity, MAX_ITEM_QUANTITY));
        Food food = foodRepository.findByIdWithCategory(foodId)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with ID: " + foodId));

        if (!food.isAvailable()) {
            throw new IllegalArgumentException(food.getName() + " is currently unavailable.");
        }

        Map<Long, Integer> cart = getOrCreateCartMap(session);
        int updatedQty = Math.min(MAX_ITEM_QUANTITY, cart.getOrDefault(foodId, 0) + safeQty);
        cart.put(foodId, updatedQty);
        session.setAttribute(SESSION_CART_KEY, cart);

        return toCartItemDTO(food, updatedQty);
    }

    @Override
    @Transactional(readOnly = true)
    public void updateQuantity(HttpSession session, Long foodId, int quantity) {
        if (foodId == null) {
            return;
        }
        Map<Long, Integer> cart = getOrCreateCartMap(session);
        if (quantity <= 0) {
            cart.remove(foodId);
        } else {
            if (!foodRepository.existsById(foodId)) {
                throw new ResourceNotFoundException("Food item not found with ID: " + foodId);
            }
            cart.put(foodId, Math.min(quantity, MAX_ITEM_QUANTITY));
        }
        session.setAttribute(SESSION_CART_KEY, cart);
    }

    @Override
    public void removeItem(HttpSession session, Long foodId) {
        if (foodId == null) {
            return;
        }
        Map<Long, Integer> cart = getOrCreateCartMap(session);
        cart.remove(foodId);
        session.setAttribute(SESSION_CART_KEY, cart);
    }

    @Override
    public void clearCart(HttpSession session) {
        session.removeAttribute(SESSION_CART_KEY);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CartItemDTO> getCartItems(HttpSession session) {
        Map<Long, Integer> cart = getOrCreateCartMap(session);
        if (cart.isEmpty()) {
            return List.of();
        }

        List<Food> foods = foodRepository.findAllByIdInWithCategory(cart.keySet());
        Map<Long, Food> foodMap = new HashMap<>();
        for (Food food : foods) {
            foodMap.put(food.getId(), food);
        }

        List<CartItemDTO> items = new ArrayList<>();
        Iterator<Map.Entry<Long, Integer>> iterator = cart.entrySet().iterator();
        boolean modified = false;
        while (iterator.hasNext()) {
            Map.Entry<Long, Integer> entry = iterator.next();
            Food food = foodMap.get(entry.getKey());
            if (food == null || !food.isAvailable() || entry.getValue() <= 0) {
                iterator.remove();
                modified = true;
                continue;
            }
            items.add(toCartItemDTO(food, entry.getValue()));
        }
        if (modified) {
            session.setAttribute(SESSION_CART_KEY, cart);
        }
        return items;
    }

    @Override
    @Transactional(readOnly = true)
    public int getTotalItemCount(HttpSession session) {
        return getCartItems(session).stream()
                .mapToInt(CartItemDTO::getQuantity)
                .sum();
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getGrandTotal(HttpSession session) {
        return getCartItems(session).stream()
                .map(CartItemDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isEmpty(HttpSession session) {
        return getCartItems(session).isEmpty();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderReviewDTO buildOrderReview(HttpSession session, User customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer must be logged in to review an order.");
        }
        List<CartItemDTO> items = getCartItems(session);
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Your cart is empty. Add items before reviewing your order.");
        }
        int totalItems = items.stream().mapToInt(CartItemDTO::getQuantity).sum();
        BigDecimal grandTotal = items.stream()
                .map(CartItemDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new OrderReviewDTO(
                customer.getFullName(),
                customer.getMobileNumber(),
                customer.getEmail(),
                items,
                totalItems,
                grandTotal,
                PriceFormatter.formatInr(grandTotal)
        );
    }

    @Override
    public void savePendingCartItem(HttpSession session, Long foodId, int quantity, String returnUrl) {
        if (foodId == null) {
            return;
        }
        session.setAttribute(PENDING_FOOD_ID_KEY, foodId);
        session.setAttribute(PENDING_QUANTITY_KEY, Math.max(1, Math.min(quantity, MAX_ITEM_QUANTITY)));
        session.setAttribute(PENDING_RETURN_URL_KEY, sanitizeReturnUrl(returnUrl));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<String> applyPendingCartItemIfPresent(HttpSession session) {
        Object foodIdObj = session.getAttribute(PENDING_FOOD_ID_KEY);
        if (!(foodIdObj instanceof Long foodId)) {
            return Optional.empty();
        }
        Object qtyObj = session.getAttribute(PENDING_QUANTITY_KEY);
        int qty = (qtyObj instanceof Integer q) ? q : 1;

        session.removeAttribute(PENDING_FOOD_ID_KEY);
        session.removeAttribute(PENDING_QUANTITY_KEY);

        CartItemDTO added = addItem(session, foodId, qty);
        return Optional.of(added.getFoodName());
    }

    @Override
    public String consumePendingReturnUrl(HttpSession session) {
        Object returnUrlObj = session.getAttribute(PENDING_RETURN_URL_KEY);
        session.removeAttribute(PENDING_RETURN_URL_KEY);
        if (returnUrlObj instanceof String url) {
            return sanitizeReturnUrl(url);
        }
        return "/menu";
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getOrCreateCartMap(HttpSession session) {
        Object existing = session.getAttribute(SESSION_CART_KEY);
        if (existing instanceof Map<?, ?> rawMap) {
            Map<Long, Integer> copy = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : rawMap.entrySet()) {
                if (entry.getKey() instanceof Long key && entry.getValue() instanceof Integer val) {
                    copy.put(key, val);
                }
            }
            return copy;
        }
        return new LinkedHashMap<>();
    }

    private CartItemDTO toCartItemDTO(Food food, int quantity) {
        BigDecimal unitPrice = food.getPrice();
        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        return new CartItemDTO(
                food.getId(),
                food.getName(),
                food.getCategory().getName(),
                unitPrice,
                quantity,
                subtotal,
                PriceFormatter.formatInr(unitPrice),
                PriceFormatter.formatInr(subtotal)
        );
    }

    private String sanitizeReturnUrl(String returnUrl) {
        if (returnUrl == null || returnUrl.isBlank()) {
            return "/menu";
        }
        String trimmed = returnUrl.trim();
        if (!trimmed.startsWith("/") || trimmed.startsWith("//")) {
            return "/menu";
        }
        return trimmed;
    }
}
