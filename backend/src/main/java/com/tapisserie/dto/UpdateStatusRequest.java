package com.tapisserie.dto;

import com.tapisserie.model.RequestStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull RequestStatus status
) {}
