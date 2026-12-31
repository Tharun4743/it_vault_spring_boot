package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.AcademicClass;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AcademicClassRepository extends JpaRepository<AcademicClass, UUID> {
    List<AcademicClass> findByDepartmentId(UUID departmentId);
}
