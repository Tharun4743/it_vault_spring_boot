package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.AcademicClass;
import com.vsbec.itvault.entity.Department;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.AcademicClassRepository;
import com.vsbec.itvault.repository.DepartmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class AcademicController {

    private final DepartmentRepository departmentRepository;
    private final AcademicClassRepository classRepository;

    public AcademicController(DepartmentRepository departmentRepository,
                              AcademicClassRepository classRepository) {
        this.departmentRepository = departmentRepository;
        this.classRepository = classRepository;
    }

    @GetMapping("/public/academic-structure")
    public ResponseEntity<Map<String, Object>> getPublicAcademicStructure() {
        return ResponseEntity.ok(Map.of(
                "departments", departmentRepository.findAll(),
                "classes", classRepository.findAll()
        ));
    }

    @GetMapping("/departments")
    public ResponseEntity<List<Department>> listDepartments() {
        return ResponseEntity.ok(departmentRepository.findAll());
    }

    @PostMapping("/departments")
    @PreAuthorize("hasRole('SUPREME_ADMIN')")
    public ResponseEntity<Department> createDepartment(@RequestBody Department dept) {
        return ResponseEntity.ok(departmentRepository.save(dept));
    }

    @DeleteMapping("/departments/{id}")
    @PreAuthorize("hasRole('SUPREME_ADMIN')")
    public ResponseEntity<Map<String, Object>> deleteDepartment(@PathVariable UUID id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department not found");
        }
        departmentRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @GetMapping("/classes")
    public ResponseEntity<List<AcademicClass>> listClasses(@RequestParam(required = false) UUID departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(classRepository.findByDepartmentId(departmentId));
        }
        return ResponseEntity.ok(classRepository.findAll());
    }

    @PostMapping("/classes")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<AcademicClass> createClass(@RequestBody AcademicClass academicClass) {
        return ResponseEntity.ok(classRepository.save(academicClass));
    }

    @DeleteMapping("/classes/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> deleteClass(@PathVariable UUID id) {
        if (!classRepository.existsById(id)) {
            throw new ResourceNotFoundException("Class not found");
        }
        classRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
