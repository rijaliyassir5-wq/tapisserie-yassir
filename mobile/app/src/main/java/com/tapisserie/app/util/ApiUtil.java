package com.tapisserie.app.util;

import org.json.JSONObject;

import retrofit2.Response;

public final class ApiUtil {

    private ApiUtil() {}

    /** Extracts the backend {"message": "..."} field, falling back to a generic message. */
    public static String parseError(Response<?> response) {
        try {
            if (response.errorBody() != null) {
                String body = response.errorBody().string();
                JSONObject json = new JSONObject(body);
                if (json.has("message")) {
                    return json.getString("message");
                }
            }
        } catch (Exception ignored) {
            // fall through
        }
        if (response.code() == 401) return "Session expirée, reconnectez-vous.";
        if (response.code() == 403) return "Accès refusé.";
        return "Erreur serveur (" + response.code() + ")";
    }
}
