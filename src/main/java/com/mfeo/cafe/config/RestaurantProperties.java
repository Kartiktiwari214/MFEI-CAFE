package com.mfeo.cafe.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mfeo.restaurant")
public class RestaurantProperties {

    private String name = "MFEO Cafe & Restaurant";
    private String whatsappNumber = "917869547106";
    private String whatsappDisplay = "+91 7869547106";
    private String whatsappBaseUrl = "https://wa.me/";
    private String unverifiedContact = "889949293";
    private String address = "MFEO Cafe & Restaurant, Indore - Ujjain Road, Opposite to SVVV, Near Escape Cafe, Baroli, Indore, Madhya Pradesh - 453111, India.";
    private String mapsUrl = "https://maps.app.goo.gl/ATjTdMhnTJV5g9yq7";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWhatsappNumber() {
        return whatsappNumber;
    }

    public void setWhatsappNumber(String whatsappNumber) {
        this.whatsappNumber = whatsappNumber;
    }

    public String getWhatsappDisplay() {
        return whatsappDisplay;
    }

    public void setWhatsappDisplay(String whatsappDisplay) {
        this.whatsappDisplay = whatsappDisplay;
    }

    public String getWhatsappBaseUrl() {
        return whatsappBaseUrl;
    }

    public void setWhatsappBaseUrl(String whatsappBaseUrl) {
        this.whatsappBaseUrl = whatsappBaseUrl;
    }

    public String getUnverifiedContact() {
        return unverifiedContact;
    }

    public void setUnverifiedContact(String unverifiedContact) {
        this.unverifiedContact = unverifiedContact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMapsUrl() {
        return mapsUrl;
    }

    public void setMapsUrl(String mapsUrl) {
        this.mapsUrl = mapsUrl;
    }

    public String getWhatsappChatUrl() {
        String base = whatsappBaseUrl.endsWith("/") ? whatsappBaseUrl : whatsappBaseUrl + "/";
        String digits = whatsappNumber == null ? "" : whatsappNumber.replaceAll("[^0-9]", "");
        return base + digits;
    }
}
