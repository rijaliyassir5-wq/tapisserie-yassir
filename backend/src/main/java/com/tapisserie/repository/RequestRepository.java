package com.tapisserie.repository;

import com.tapisserie.model.Request;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<Request> findAllByOrderByCreatedAtDesc();
}
