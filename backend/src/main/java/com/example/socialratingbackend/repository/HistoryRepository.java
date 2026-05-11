package com.example.socialratingbackend.repository;

import com.example.socialratingbackend.model.HistoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistoryRepository extends JpaRepository<HistoryItem, Long> {
    List<HistoryItem> findByUserIdOrderByCreatedAtDesc(Long userId);
}
