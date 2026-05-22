package com.tapisserie.app.data.model;

/** Matches the backend OfferDto. */
public class OfferModel {
    public long id;
    public long requestId;
    public Double price;
    public String description;
    public String deliveryDelay;
    public String status;     // SENT | ACCEPTED | REJECTED
    public String createdAt;
}
