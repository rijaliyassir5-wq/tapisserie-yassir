package com.tapisserie.dto;

import com.tapisserie.model.OfferStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateOfferStatusRequest(
        @NotNull OfferStatus status
) {}
