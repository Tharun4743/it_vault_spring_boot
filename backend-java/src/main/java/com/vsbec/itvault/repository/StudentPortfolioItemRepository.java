package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.StudentPortfolioItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface StudentPortfolioItemRepository extends JpaRepository<StudentPortfolioItem, UUID> {
    List<StudentPortfolioItem> findByUserIdOrderByCreatedAtDesc(UUID userId);
    List<StudentPortfolioItem> findByUserIdAndSectionOrderByCreatedAtDesc(UUID userId, String section);
}
