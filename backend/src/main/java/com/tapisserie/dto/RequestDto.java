package com.tapisserie.dto;

import com.tapisserie.model.Request;
import com.tapisserie.model.RequestStatus;

import java.time.Instant;

public record RequestDto(
        Long id,
        Long userId,
        String userFullname,
        String userPhone,
        String roomType,
        Double width,
        Double height,
        Double length,
        String image,
        Double latitude,
        Double longitude,
        RequestStatus status,
        Instant createdAt
) {
    public static RequestDto from(Request r) {
        return new RequestDto(
                r.getId(),
                r.getUser().getId(),
                r.getUser().getFullname(),
                r.getUser().getPhone(),
                r.getRoomType(),
                r.getWidth(),
                r.getHeight(),
                r.getLength(),
                r.getImage(),
                r.getLatitude(),
                r.getLongitude(),
                r.getStatus(),
                r.getCreatedAt()
        );
    }
}
