package com.tapisserie.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateOfferRequest(
        @NotNull Long requestId,
        @NotNull @Positive Double price,
        String description,
        String deliveryDelay
) {}
