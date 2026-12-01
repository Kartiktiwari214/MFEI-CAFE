package com.mfeo.cafe.dto;

import java.math.BigDecimal;
import java.util.List;

public class OrderReviewDTO {

    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private List<CartItemDTO> items;
    private int totalItems;
    private BigDecimal grandTotal;
    private String formattedGrandTotal;

    public OrderReviewDTO() {
    }

    public OrderReviewDTO(String customerName, String customerMobile, String customerEmail,
                          List<CartItemDTO> items, int totalItems,
                          BigDecimal grandTotal, String formattedGrandTotal) {
        this.customerName = customerName;
        this.customerMobile = customerMobile;
        this.customerEmail = customerEmail;
        this.items = items;
        this.totalItems = totalItems;
        this.grandTotal = grandTotal;
        this.formattedGrandTotal = formattedGrandTotal;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public List<CartItemDTO> getItems() {
        return items;
    }

    public void setItems(List<CartItemDTO> items) {
        this.items = items;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        this.totalItems = totalItems;
    }

    public BigDecimal getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(BigDecimal grandTotal) {
        this.grandTotal = grandTotal;
    }

    public String getFormattedGrandTotal() {
        return formattedGrandTotal;
    }

    public void setFormattedGrandTotal(String formattedGrandTotal) {
        this.formattedGrandTotal = formattedGrandTotal;
    }
}
