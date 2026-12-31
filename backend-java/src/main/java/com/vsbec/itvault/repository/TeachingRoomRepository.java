package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.TeachingRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TeachingRoomRepository extends JpaRepository<TeachingRoom, UUID> {
    Optional<TeachingRoom> findByCode(String code);
    List<TeachingRoom> findByStatusOrderByCreatedAtDesc(String status);
}
