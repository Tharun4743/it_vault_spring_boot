package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.Task;
import com.vsbec.itvault.entity.TaskSubmission;
import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.repository.SubmissionReviewRepository;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubmissionWorkflowServiceTest {

    @Mock private TaskSubmissionRepository submissionRepository;
    @Mock private SubmissionReviewRepository reviewRepository;
    @Mock private TaskRepository taskRepository;
    @Mock private UserRepository userRepository;

    @InjectMocks private SubmissionWorkflowService service;

    private UUID submissionId;
    private TaskSubmission submission;
    private User coordinator;
    private User advisor;
    private User hod;
    private User student;

    @BeforeEach
    void setUp() {
        submissionId = UUID.randomUUID();
        submission = new TaskSubmission();
        submission.setId(submissionId);
        submission.setStatus("SUBMITTED");
        Task task = new Task();
        task.setId(UUID.randomUUID());
        task.setStatus("OPEN");
        submission.setTask(task);

        coordinator = new User();
        coordinator.setId(UUID.randomUUID());
        coordinator.setRole("STUDENT");
        coordinator.setIsCoordinator(true);

        advisor = new User();
        advisor.setId(UUID.randomUUID());
        advisor.setRole("CLASS_ADVISOR");

        hod = new User();
        hod.setId(UUID.randomUUID());
        hod.setRole("HOD");

        student = new User();
        student.setId(UUID.randomUUID());
        student.setRole("STUDENT");
        student.setIsCoordinator(false);

        when(submissionRepository.findById(submissionId)).thenReturn(Optional.of(submission));
        when(submissionRepository.save(any(TaskSubmission.class))).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void fullApprovalChainWorks() {
        when(userRepository.findById(coordinator.getId())).thenReturn(Optional.of(coordinator));
        when(userRepository.findById(advisor.getId())).thenReturn(Optional.of(advisor));
        when(userRepository.findById(hod.getId())).thenReturn(Optional.of(hod));

        TaskSubmission s1 = service.review(submissionId, coordinator.getId(), "COORDINATOR_APPROVED", "Looks good");
        assertEquals("COORDINATOR_APPROVED", s1.getStatus());

        TaskSubmission s2 = service.review(submissionId, advisor.getId(), "ADVISOR_APPROVED", "Verified by advisor");
        assertEquals("ADVISOR_APPROVED", s2.getStatus());

        TaskSubmission s3 = service.review(submissionId, hod.getId(), "VERIFIED", "Final HOD approval");
        assertEquals("VERIFIED", s3.getStatus());
    }

    @Test
    void regularStudentCannotApprove() {
        when(userRepository.findById(student.getId())).thenReturn(Optional.of(student));
        assertThrows(AccessDeniedException.class,
                () -> service.review(submissionId, student.getId(), "COORDINATOR_APPROVED", "self approve"));
    }

    @Test
    void hodCannotSkipAdvisorApproval() {
        when(userRepository.findById(hod.getId())).thenReturn(Optional.of(hod));
        assertThrows(BadRequestException.class,
                () -> service.review(submissionId, hod.getId(), "VERIFIED", "skipping advisor"));
    }
}
