package com.tapisserie.service;

import com.tapisserie.dto.UpdateProfileRequest;
import com.tapisserie.dto.UserDto;
import com.tapisserie.exception.NotFoundException;
import com.tapisserie.model.Role;
import com.tapisserie.model.User;
import com.tapisserie.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable"));
    }

    public UserDto updateProfile(Long userId, UpdateProfileRequest req) {
        User user = getById(userId);
        user.setFullname(req.fullname());
        user.setPhone(req.phone());
        user.setAddress(req.address());
        return UserDto.from(userRepository.save(user));
    }

    /** Used by the admin dashboard to list all clients. */
    public List<UserDto> listClients() {
        return userRepository.findByRole(Role.CLIENT).stream()
                .map(UserDto::from)
                .toList();
    }

    /** The support contact (first admin) that clients chat with from the mobile app. */
    public UserDto getSupport() {
        return userRepository.findByRole(Role.ADMIN).stream()
                .findFirst()
                .map(UserDto::from)
                .orElseThrow(() -> new NotFoundException("Aucun support disponible"));
    }
}
