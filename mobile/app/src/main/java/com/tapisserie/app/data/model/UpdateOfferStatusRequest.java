package com.tapisserie.app.data.model;

public class UpdateOfferStatusRequest {
    public String status;   // ACCEPTED | REJECTED

    public UpdateOfferStatusRequest(String status) {
        this.status = status;
    }
}
