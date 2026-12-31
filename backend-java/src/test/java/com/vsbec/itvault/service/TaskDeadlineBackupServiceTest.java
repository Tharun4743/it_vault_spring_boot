package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.SyncJobState;
import com.vsbec.itvault.entity.Task;
import com.vsbec.itvault.repository.SyncJobStateRepository;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskDeadlineBackupServiceTest {

    @Mock private TaskRepository taskRepository;
    @Mock private TaskSubmissionRepository submissionRepository;
    @Mock private SyncJobStateRepository syncJobStateRepository;
    @InjectMocks private TaskDeadlineBackupService service;

    @Test
    void backupTaskUpdatesTaskAndSyncJobState() {
        UUID taskId = UUID.randomUUID();
        Task task = new Task();
        task.setId(taskId);
        task.setDeadline(Instant.now());

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(submissionRepository.findByTaskId(taskId)).thenReturn(List.of());
        when(syncJobStateRepository.findById("task_deadline_backup")).thenReturn(Optional.empty());
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));
        when(syncJobStateRepository.save(any(SyncJobState.class))).thenAnswer(inv -> inv.getArgument(0));

        var result = service.backupTask(taskId);
        assertEquals(taskId, result.get("task_id"));
        assertNotNull(result.get("backup_file_path"));
        verify(syncJobStateRepository, times(1)).save(any(SyncJobState.class));
    }
}
