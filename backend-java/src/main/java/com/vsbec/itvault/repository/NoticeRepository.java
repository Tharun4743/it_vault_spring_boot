package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface NoticeRepository extends JpaRepository<Notice, UUID> {
    List<Notice> findAllByOrderByIsPinnedDescCreatedAtDesc();
}
