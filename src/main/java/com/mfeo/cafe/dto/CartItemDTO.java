package com.mfeo.cafe.dto;

import java.math.BigDecimal;

public class CartItemDTO {

    private Long foodId;
    private String foodName;
    private String categoryName;
    private BigDecimal unitPrice;
    private int quantity;
    private BigDecimal subtotal;
    private String formattedUnitPrice;
    private String formattedSubtotal;

    public CartItemDTO() {
    }

    public CartItemDTO(Long foodId, String foodName, String categoryName,
                       BigDecimal unitPrice, int quantity, BigDecimal subtotal,
                       String formattedUnitPrice, String formattedSubtotal) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.categoryName = categoryName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.subtotal = subtotal;
        this.formattedUnitPrice = formattedUnitPrice;
        this.formattedSubtotal = formattedSubtotal;
    }

    public Long getFoodId() {
        return foodId;
    }

    public void setFoodId(Long foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getFormattedUnitPrice() {
        return formattedUnitPrice;
    }

    public void setFormattedUnitPrice(String formattedUnitPrice) {
        this.formattedUnitPrice = formattedUnitPrice;
    }

    public String getFormattedSubtotal() {
        return formattedSubtotal;
    }

    public void setFormattedSubtotal(String formattedSubtotal) {
        this.formattedSubtotal = formattedSubtotal;
    }
}
