package com.mfeo.cafe.dto;

public class WhatsAppOrderDTO {

    private String message;
    private String redirectUrl;
    private String displayPhoneNumber;

    public WhatsAppOrderDTO() {
    }

    public WhatsAppOrderDTO(String message, String redirectUrl, String displayPhoneNumber) {
        this.message = message;
        this.redirectUrl = redirectUrl;
        this.displayPhoneNumber = displayPhoneNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }

    public String getDisplayPhoneNumber() {
        return displayPhoneNumber;
    }

    public void setDisplayPhoneNumber(String displayPhoneNumber) {
        this.displayPhoneNumber = displayPhoneNumber;
    }
}
