package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.SyncJobState;
import com.vsbec.itvault.entity.Task;
import com.vsbec.itvault.repository.SyncJobStateRepository;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Service
public class TaskDeadlineBackupService {

    private static final Logger log = LoggerFactory.getLogger(TaskDeadlineBackupService.class);
    private static final String JOB_NAME = "task_deadline_backup";

    private final TaskRepository taskRepository;
    private final TaskSubmissionRepository submissionRepository;
    private final SyncJobStateRepository syncJobStateRepository;

    public TaskDeadlineBackupService(TaskRepository taskRepository,
                                     TaskSubmissionRepository submissionRepository,
                                     SyncJobStateRepository syncJobStateRepository) {
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
        this.syncJobStateRepository = syncJobStateRepository;
    }

    @Transactional
    public Map<String, Object> backupTask(UUID taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + taskId));
        int submissionCount = submissionRepository.findByTaskId(taskId).size();
        Instant now = Instant.now();
        task.setBackedUpDeadline(task.getDeadline());
        task.setBackupFilePath("db-snapshot/task-" + taskId + "-" + now.toEpochMilli() + ".json");
        task.setBackupTakenAt(now);
        task.setUpdatedAt(now);
        taskRepository.save(task);

        SyncJobState state = syncJobStateRepository.findById(JOB_NAME).orElseGet(() -> {
            SyncJobState s = new SyncJobState();
            s.setJobName(JOB_NAME);
            return s;
        });
        state.setStatus("COMPLETED");
        state.setUpdatedAt(now);
        syncJobStateRepository.save(state);

        log.info("Recorded backup metadata for task {} ({} submissions)", taskId, submissionCount);
        return Map.of(
                "task_id", taskId,
                "backup_file_path", task.getBackupFilePath(),
                "submission_count", submissionCount,
                "backed_up_at", now.toString()
        );
    }
}
