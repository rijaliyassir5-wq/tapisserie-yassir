package com.tapisserie.service;

import com.tapisserie.dto.CreateRequestRequest;
import com.tapisserie.dto.RequestDto;
import com.tapisserie.exception.NotFoundException;
import com.tapisserie.model.Request;
import com.tapisserie.model.RequestStatus;
import com.tapisserie.model.User;
import com.tapisserie.repository.RequestRepository;
import com.tapisserie.security.AppUserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    private final RequestRepository requestRepository;
    private final UserService userService;

    public RequestService(RequestRepository requestRepository, UserService userService) {
        this.requestRepository = requestRepository;
        this.userService = userService;
    }

    public RequestDto create(Long userId, CreateRequestRequest req) {
        User user = userService.getById(userId);
        Request request = Request.builder()
                .user(user)
                .roomType(req.roomType())
                .width(req.width())
                .height(req.height())
                .length(req.length())
                .image(req.image())
                .latitude(req.latitude())
                .longitude(req.longitude())
                .status(RequestStatus.PENDING)
                .build();
        return RequestDto.from(requestRepository.save(request));
    }

    /** Clients see their own requests; the admin sees all. */
    public List<RequestDto> listForUser(Long userId, boolean isAdmin) {
        List<Request> requests = isAdmin
                ? requestRepository.findAllByOrderByCreatedAtDesc()
                : requestRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return requests.stream().map(RequestDto::from).toList();
    }

    public RequestDto get(Long id, AppUserDetails viewer) {
        return RequestDto.from(findAccessible(id, viewer));
    }

    /** Answers "not found" for someone else's request, so its existence is not revealed. */
    public Request findAccessible(Long id, AppUserDetails viewer) {
        Request request = findEntity(id);
        if (!viewer.canAccessDataOf(request.getUser().getId())) {
            throw new NotFoundException("Demande introuvable");
        }
        return request;
    }

    public Request findEntity(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Demande introuvable"));
    }

    public RequestDto updateStatus(Long id, RequestStatus status) {
        Request request = findEntity(id);
        request.setStatus(status);
        return RequestDto.from(requestRepository.save(request));
    }
}
