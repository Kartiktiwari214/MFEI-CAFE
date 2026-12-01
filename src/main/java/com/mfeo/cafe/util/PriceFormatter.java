package com.mfeo.cafe.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PriceFormatter {

    private PriceFormatter() {
    }

    public static String formatInr(BigDecimal amount) {
        if (amount == null) {
            return "₹0";
        }
        BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_UP);
        BigDecimal stripped = scaled.stripTrailingZeros();
        if (stripped.scale() <= 0) {
            return "₹" + stripped.toPlainString();
        }
        return "₹" + scaled.toPlainString();
    }
}
