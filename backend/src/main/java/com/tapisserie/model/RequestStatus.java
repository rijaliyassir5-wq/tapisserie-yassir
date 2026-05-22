package com.tapisserie.model;

/**
 * Lifecycle of a tapestry request.
 * PENDING      -> en attente
 * VALIDATED    -> validée
 * IN_DELIVERY  -> en livraison
 * COMPLETED    -> terminée
 */
public enum RequestStatus {
    PENDING,
    VALIDATED,
    IN_DELIVERY,
    COMPLETED
}
