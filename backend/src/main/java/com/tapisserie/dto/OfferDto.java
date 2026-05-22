package com.tapisserie.dto;

import com.tapisserie.model.Offer;
import com.tapisserie.model.OfferStatus;

import java.time.Instant;

public record OfferDto(
        Long id,
        Long requestId,
        Double price,
        String description,
        String deliveryDelay,
        OfferStatus status,
        Instant createdAt
) {
    public static OfferDto from(Offer o) {
        return new OfferDto(o.getId(), o.getRequest().getId(), o.getPrice(),
                o.getDescription(), o.getDeliveryDelay(), o.getStatus(), o.getCreatedAt());
    }
}
