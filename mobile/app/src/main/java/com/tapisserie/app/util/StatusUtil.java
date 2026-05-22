package com.tapisserie.app.util;

import android.graphics.Color;

/** Maps backend status codes to French labels and chip colors. */
public final class StatusUtil {

    private StatusUtil() {}

    public static String requestLabel(String status) {
        if (status == null) return "—";
        switch (status) {
            case "PENDING": return "En attente";
            case "VALIDATED": return "Validée";
            case "IN_DELIVERY": return "En livraison";
            case "COMPLETED": return "Terminée";
            default: return status;
        }
    }

    public static int requestColor(String status) {
        if (status == null) return Color.GRAY;
        switch (status) {
            case "PENDING": return Color.parseColor("#ED6C02");
            case "VALIDATED": return Color.parseColor("#0288D1");
            case "IN_DELIVERY": return Color.parseColor("#6D4C41");
            case "COMPLETED": return Color.parseColor("#2E7D32");
            default: return Color.GRAY;
        }
    }

    public static String offerLabel(String status) {
        if (status == null) return "—";
        switch (status) {
            case "SENT": return "Envoyée";
            case "ACCEPTED": return "Acceptée";
            case "REJECTED": return "Refusée";
            default: return status;
        }
    }
}
