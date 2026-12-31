# BUSINESS_LOGIC_COMPARISON

Comparison of all 13 original `services/*.ts` files against `backend-java/`:

| Old Service | Java Equivalent | Status |
|---|---|---|
| `codingSandboxService.ts` | `integration/Judge0Service.java` | PARTIAL |
| `telegramService.ts` | `integration/TelegramService.java` + `TelegramController` | PARTIAL |
| `emailService.ts` | `integration/EmailService.java` | PARTIAL |
| `githubSyncService.ts` | `integration/GitHubSyncService.java` | PARTIAL |
| `imageCleanupService.ts` | `integration/CloudinaryService.java` | PARTIAL |
| `notificationService.ts` | `controller/NotificationController.java` | PARTIAL |
| `pushNotificationService.ts` | `controller/PushNotificationController.java` | PARTIAL |
| `codingTelemetryService.ts` | `controller/LeetCodeController.java` | PARTIAL |
| `hrReportService.ts` | `controller/IndustryController.java` | PARTIAL |
| `sentryService.ts` | `controller/TelemetryController.java` | PARTIAL |
| `dbBackupService.ts` | `controller/AdminController.java` | PARTIAL |
| `taskDeadlineBackupService.ts` | `controller/TaskController.java` | PARTIAL |
| `studentDirectoryService.ts` | `controller/AdminController.java` | PARTIAL |
