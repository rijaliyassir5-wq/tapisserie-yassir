package com.tapisserie.repository;

import com.tapisserie.model.Offer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OfferRepository extends JpaRepository<Offer, Long> {
    List<Offer> findByRequestIdOrderByCreatedAtDesc(Long requestId);
    List<Offer> findByRequestUserIdOrderByCreatedAtDesc(Long userId);
}
