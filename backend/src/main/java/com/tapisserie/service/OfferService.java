package com.tapisserie.service;

import com.tapisserie.dto.CreateOfferRequest;
import com.tapisserie.dto.OfferDto;
import com.tapisserie.exception.NotFoundException;
import com.tapisserie.model.Offer;
import com.tapisserie.model.OfferStatus;
import com.tapisserie.model.Request;
import com.tapisserie.repository.OfferRepository;
import com.tapisserie.security.AppUserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferService {

    private final OfferRepository offerRepository;
    private final RequestService requestService;

    public OfferService(OfferRepository offerRepository, RequestService requestService) {
        this.offerRepository = offerRepository;
        this.requestService = requestService;
    }

    public OfferDto create(CreateOfferRequest req) {
        Request request = requestService.findEntity(req.requestId());
        Offer offer = Offer.builder()
                .request(request)
                .price(req.price())
                .description(req.description())
                .deliveryDelay(req.deliveryDelay())
                .status(OfferStatus.SENT)
                .build();
        return OfferDto.from(offerRepository.save(offer));
    }

    public List<OfferDto> listByRequest(Long requestId, AppUserDetails viewer) {
        requestService.findAccessible(requestId, viewer);
        return offerRepository.findByRequestIdOrderByCreatedAtDesc(requestId).stream()
                .map(OfferDto::from)
                .toList();
    }

    public List<OfferDto> listForClient(Long userId) {
        return offerRepository.findByRequestUserIdOrderByCreatedAtDesc(userId).stream()
                .map(OfferDto::from)
                .toList();
    }

    public OfferDto updateStatus(Long offerId, OfferStatus status, AppUserDetails viewer) {
        Offer offer = offerRepository.findById(offerId)
                .filter(o -> viewer.canAccessDataOf(o.getRequest().getUser().getId()))
                .orElseThrow(() -> new NotFoundException("Offre introuvable"));
        offer.setStatus(status);
        return OfferDto.from(offerRepository.save(offer));
    }
}
