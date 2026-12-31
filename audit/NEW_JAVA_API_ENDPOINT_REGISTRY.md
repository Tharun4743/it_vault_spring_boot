# NEW_JAVA_API_ENDPOINT_REGISTRY

Source: `backend-java/src/main/java/com/vsbec/itvault/controller/*.java` (https://github.com/Tharun4743/it_vault_spring_boot)

| Controller | Mapping Annotation |
|---|---|
| `AcademicController.java` | `@RequestMapping("/api")` |
| `AcademicController.java` | `@GetMapping("/public/academic-structure")` |
| `AcademicController.java` | `@GetMapping("/departments")` |
| `AcademicController.java` | `@PostMapping("/departments")` |
| `AcademicController.java` | `@DeleteMapping("/departments/{id}")` |
| `AcademicController.java` | `@GetMapping("/classes")` |
| `AcademicController.java` | `@PostMapping("/classes")` |
| `AcademicController.java` | `@DeleteMapping("/classes/{id}")` |
| `AdminController.java` | `@RequestMapping("/api/admin")` |
| `AdminController.java` | `@GetMapping("/system-controls")` |
| `AdminController.java` | `@PostMapping("/system-controls")` |
| `AdminController.java` | `@GetMapping("/export-db-snapshot")` |
| `AdminController.java` | `@PostMapping("/init-db")` |
| `AdminController.java` | `@PostMapping("/purge-old-screenshots")` |
| `AdminController.java` | `@PostMapping("/generate-student-directory")` |
| `AdminController.java` | `@PostMapping("/fix-anomalous-data")` |
| `AuthController.java` | `@RequestMapping("/api/auth")` |
| `AuthController.java` | `@PostMapping("/login")` |
| `AuthController.java` | `@GetMapping("/me")` |
| `BootstrapController.java` | `@RequestMapping("/api")` |
| `BootstrapController.java` | `@GetMapping({"/bootstrap", "/refresh"})` |
| `BootstrapController.java` | `@GetMapping("/stats/student")` |
| `BootstrapController.java` | `@GetMapping("/tasks/meta/options")` |
| `CodingAssessmentController.java` | `@RequestMapping("/api")` |
| `CodingAssessmentController.java` | `@GetMapping("/student/coding-assessments")` |
| `CodingAssessmentController.java` | `@GetMapping("/industry/coding-assessments")` |
| `CodingAssessmentController.java` | `@PostMapping("/industry/coding-assessments")` |
| `CodingAssessmentController.java` | `@RequestMapping(value = "/industry/coding-assessments/{id}/publish",` |
| `CodingAssessmentController.java` | `@GetMapping("/industry/coding-assessments/{id}")` |
| `CodingAssessmentController.java` | `@GetMapping("/industry/coding-assessments/{id}/questions")` |
| `CodingAssessmentController.java` | `@PostMapping("/industry/coding-assessments/{id}/questions")` |
| `CodingAssessmentController.java` | `@PutMapping("/industry/coding-assessments/{id}/questions/{questionId}")` |
| `CodingAssessmentController.java` | `@DeleteMapping("/industry/coding-assessments/{id}/questions/{questionId}")` |
| `CodingAssessmentController.java` | `@GetMapping("/industry/coding-assessments/{id}/results")` |
| `CodingAssessmentController.java` | `@PostMapping("/student/coding-assessments/{id}/start")` |
| `CodingAssessmentController.java` | `@GetMapping("/student/coding-assessments/{id}/attempt")` |
| `CodingAssessmentController.java` | `@PostMapping("/student/coding-assessments/draft")` |
| `CodingAssessmentController.java` | `@PostMapping("/student/coding-assessments/run")` |
| `CodingAssessmentController.java` | `@PostMapping("/student/coding-assessments/submit")` |
| `CodingAssessmentController.java` | `@PostMapping("/student/coding-assessments/{id}/finish")` |
| `CodingAssessmentController.java` | `@PostMapping("/student/coding-assessments/proctor-event")` |
| `EmailAndStreamController.java` | `@RequestMapping("/api")` |
| `EmailAndStreamController.java` | `@GetMapping("/email-service/status")` |
| `EmailAndStreamController.java` | `@GetMapping(value = "/stream/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)` |
| `GitHubController.java` | `@RequestMapping("/api")` |
| `GitHubController.java` | `@GetMapping("/github/daily-commits/date/{date}")` |
| `GitHubController.java` | `@GetMapping("/github/progress/weekly")` |
| `GitHubController.java` | `@GetMapping("/github/stats")` |
| `GitHubController.java` | `@PostMapping("/github/sync/daily-commits/{studentId}")` |
| `GitHubController.java` | `@GetMapping("/github/targets")` |
| `GitHubController.java` | `@PostMapping("/github/targets")` |
| `GitHubController.java` | `@DeleteMapping("/github/targets/{id}")` |
| `GitHubController.java` | `@GetMapping("/coding/progress/combined")` |
| `GitHubController.java` | `@GetMapping({"/github/export/daily", "/github/export/weekly", "/github/export/weekly-detailed", "/github/export/incomplete", "/coding/export-excel"})` |
| `HealthAndStatsController.java` | `@RequestMapping("/api")` |
| `HealthAndStatsController.java` | `@GetMapping("/health")` |
| `HealthAndStatsController.java` | `@GetMapping("/stats/supreme")` |
| `HealthAndStatsController.java` | `@GetMapping("/stats/hod")` |
| `HealthAndStatsController.java` | `@GetMapping("/stats/advisor")` |
| `HealthAndStatsController.java` | `@GetMapping("/stats/coordinator")` |
| `HealthAndStatsController.java` | `@GetMapping("/telegram/status")` |
| `HealthAndStatsController.java` | `@PostMapping("/coding/execute")` |
| `IndustryController.java` | `@RequestMapping("/api")` |
| `IndustryController.java` | `@GetMapping("/postings")` |
| `IndustryController.java` | `@GetMapping("/postings/{id}")` |
| `IndustryController.java` | `@GetMapping("/industry/postings")` |
| `IndustryController.java` | `@PostMapping("/industry/postings")` |
| `IndustryController.java` | `@PutMapping("/industry/postings/{id}")` |
| `IndustryController.java` | `@DeleteMapping("/industry/postings/{id}")` |
| `IndustryController.java` | `@PostMapping("/industry/register")` |
| `IndustryController.java` | `@GetMapping("/industry/meta/options")` |
| `IndustryController.java` | `@GetMapping("/industry/profile")` |
| `IndustryController.java` | `@PutMapping("/industry/profile")` |
| `IndustryController.java` | `@GetMapping({"/admin/industry/pending", "/admin/industry/list", "/admin/industry/analytics"})` |
| `IndustryController.java` | `@PostMapping("/admin/industry/approve/{userId}")` |
| `IndustryController.java` | `@GetMapping({"/admin/skill-demand", "/admin/placement-funnel", "/analytics/institutional-skills-heatmap"})` |
| `IndustryController.java` | `@GetMapping({"/student/recommendations", "/student/applications", "/projects"})` |
| `IndustryController.java` | `@GetMapping("/student/skill-gap/{postingId}")` |
| `IndustryController.java` | `@GetMapping("/postings/{id}/match")` |
| `IndustryController.java` | `@PostMapping("/postings/{id}/apply")` |
| `IndustryController.java` | `@DeleteMapping("/student/applications/{id}")` |
| `IndustryController.java` | `@GetMapping({"/industry/postings/{id}/ranking", "/industry/postings/{id}/applications"})` |
| `IndustryController.java` | `@PutMapping({"/industry/applications/{id}/status", "/industry/applications/{id}/interview", "/industry/applications/{id}/complete"})` |
| `IndustryController.java` | `@GetMapping({"/industry/reports-preview/{reportType}", "/industry/reports/{reportType}", "/industry/reports-logs"})` |
| `IndustryController.java` | `@PostMapping({"/industry/projects", "/projects/{id}/join"})` |
| `LeetCodeController.java` | `@RequestMapping("/api/leetcode")` |
| `LeetCodeController.java` | `@GetMapping("/targets")` |
| `LeetCodeController.java` | `@PostMapping("/targets")` |
| `LeetCodeController.java` | `@DeleteMapping("/targets/{id}")` |
| `LeetCodeController.java` | `@PostMapping("/sync")` |
| `LeetCodeController.java` | `@PostMapping("/sync/student/{studentId}")` |
| `LeetCodeController.java` | `@PostMapping("/export-backup")` |
| `LeetCodeController.java` | `@GetMapping("/stats")` |
| `LeetCodeController.java` | `@GetMapping("/progress/daily")` |
| `LeetCodeController.java` | `@GetMapping("/progress/weekly")` |
| `LeetCodeController.java` | `@GetMapping("/progress/my")` |
| `LeetCodeController.java` | `@GetMapping("/progress/student/{studentId}")` |
| `LeetCodeController.java` | `@GetMapping({"/export/daily", "/export/weekly", "/export/weekly-detailed", "/export/incomplete"})` |
| `NoticeController.java` | `@RequestMapping("/api/notices")` |
| `NoticeController.java` | `@GetMapping("/{id}")` |
| `NoticeController.java` | `@PutMapping("/{id}")` |
| `NoticeController.java` | `@PatchMapping("/{id}/pin")` |
| `NoticeController.java` | `@PostMapping("/upload")` |
| `NoticeController.java` | `@PostMapping("/{id}/broadcast")` |
| `NoticeController.java` | `@DeleteMapping("/{id}")` |
| `NotificationController.java` | `@RequestMapping("/api/notifications")` |
| `NotificationController.java` | `@RequestMapping(value = "/read-all", method = {RequestMethod.PUT, RequestMethod.PATCH})` |
| `NotificationController.java` | `@RequestMapping(value = "/{id}/read", method = {RequestMethod.PUT, RequestMethod.PATCH})` |
| `NotificationController.java` | `@GetMapping("/preferences")` |
| `NotificationController.java` | `@PutMapping("/preferences")` |
| `OtpAuthController.java` | `@RequestMapping("/api/auth")` |
| `OtpAuthController.java` | `@PostMapping("/student-signup/request-otp")` |
| `OtpAuthController.java` | `@PostMapping("/student-signup/resend-otp")` |
| `OtpAuthController.java` | `@PostMapping("/student-signup/verify-and-register")` |
| `OtpAuthController.java` | `@PostMapping("/forgot-password/request-otp")` |
| `OtpAuthController.java` | `@PostMapping("/forgot-password/verify-otp")` |
| `OtpAuthController.java` | `@PostMapping("/forgot-password/reset")` |
| `PlacementController.java` | `@RequestMapping("/api")` |
| `PlacementController.java` | `@GetMapping("/placement-stats")` |
| `PlacementController.java` | `@GetMapping("/placement/readiness-dashboard")` |
| `PlacementController.java` | `@GetMapping("/placement/my-readiness")` |
| `PushNotificationController.java` | `@RequestMapping("/api/push")` |
| `PushNotificationController.java` | `@GetMapping("/public-key")` |
| `PushNotificationController.java` | `@PostMapping("/subscribe")` |
| `PushNotificationController.java` | `@PostMapping("/renew")` |
| `PushNotificationController.java` | `@PostMapping("/unsubscribe")` |
| `PushNotificationController.java` | `@PostMapping("/test")` |
| `ReminderSettingsController.java` | `@RequestMapping("/api/reminders")` |
| `ReminderSettingsController.java` | `@GetMapping("/settings")` |
| `ReminderSettingsController.java` | `@PutMapping("/settings")` |
| `SkillAssessmentController.java` | `@RequestMapping("/api/assessment")` |
| `SkillAssessmentController.java` | `@GetMapping("/tracks")` |
| `SkillAssessmentController.java` | `@GetMapping("/questions")` |
| `SkillAssessmentController.java` | `@PostMapping("/questions/bulk")` |
| `SkillAssessmentController.java` | `@PostMapping("/capture-photo")` |
| `SkillAssessmentController.java` | `@PostMapping("/submit")` |
| `SkillAssessmentController.java` | `@GetMapping("/my-latest")` |
| `SkillAssessmentController.java` | `@GetMapping("/my-results")` |
| `SkillAssessmentController.java` | `@GetMapping("/remedial-plan")` |
| `SkillAssessmentController.java` | `@GetMapping("/hod-results")` |
| `SkillAssessmentController.java` | `@GetMapping("/target-preview")` |
| `SkillAssessmentController.java` | `@PostMapping("/trigger-announcement")` |
| `SkillAssessmentController.java` | `@GetMapping("/assignments")` |
| `StudentProfileController.java` | `@RequestMapping("/api")` |
| `StudentProfileController.java` | `@GetMapping("/student/profile")` |
| `StudentProfileController.java` | `@GetMapping("/student/profile/{studentId}")` |
| `StudentProfileController.java` | `@GetMapping("/public/portfolio/{regno}")` |
| `StudentProfileController.java` | `@PutMapping("/student/profile/personal")` |
| `StudentProfileController.java` | `@PutMapping("/student/profile/coding-profiles")` |
| `StudentProfileController.java` | `@PostMapping("/student/bulk-profiles")` |
| `StudentProfileController.java` | `@PostMapping("/student/profile/avatar")` |
| `StudentProfileController.java` | `@PatchMapping("/student/profile/public-portfolio")` |
| `StudentProfileController.java` | `@PostMapping("/student/profile/{section}")` |
| `StudentProfileController.java` | `@DeleteMapping("/student/profile/{section}/{id}")` |
| `StudentProfileController.java` | `@PostMapping("/student/profile/resume")` |
| `StudentProfileController.java` | `@PutMapping("/student/profile/career-preferences")` |
| `SubmissionController.java` | `@RequestMapping("/api/submissions")` |
| `SubmissionController.java` | `@PatchMapping("/{id}/verify")` |
| `SubmissionController.java` | `@GetMapping("/{id}/reviews")` |
| `SubmissionController.java` | `@DeleteMapping("/{id}")` |
| `SubmissionController.java` | `@PostMapping("/batch-verify")` |
| `SubmissionController.java` | `@PostMapping("/not-participating")` |
| `SubmissionController.java` | `@GetMapping("/screenshot-proxy")` |
| `SubmissionController.java` | `@PatchMapping("/{id}/unlock")` |
| `TaskController.java` | `@RequestMapping("/api/tasks")` |
| `TaskController.java` | `@GetMapping("/{id}")` |
| `TaskController.java` | `@PatchMapping("/{id}/status")` |
| `TaskController.java` | `@PatchMapping("/{id}/reopen")` |
| `TaskController.java` | `@GetMapping("/{id}/pending-students")` |
| `TaskController.java` | `@PostMapping("/{id}/send-pending-reminder")` |
| `TaskController.java` | `@PostMapping("/{id}/backup")` |
| `TaskController.java` | `@GetMapping("/{id}/backup/download")` |
| `TaskController.java` | `@DeleteMapping("/{id}")` |
| `TeachingRoomController.java` | `@RequestMapping("/api/teaching/rooms")` |
| `TeachingRoomController.java` | `@PostMapping("/{code}/join")` |
| `TeachingRoomController.java` | `@PostMapping("/{code}/end")` |
| `TeamController.java` | `@RequestMapping("/api/team")` |
| `TeamController.java` | `@GetMapping("/my")` |
| `TeamController.java` | `@GetMapping("/task/{taskId}")` |
| `TeamController.java` | `@PostMapping("/create")` |
| `TeamController.java` | `@DeleteMapping("/{id}")` |
| `TeamController.java` | `@GetMapping("/classmates/{taskId}")` |
| `TeamController.java` | `@PostMapping("/invite")` |
| `TeamController.java` | `@PostMapping("/respond")` |
| `TeamController.java` | `@PostMapping("/leave")` |
| `TeamController.java` | `@DeleteMapping("/member/{id}")` |
| `TeamController.java` | `@GetMapping("/submissions")` |
| `TeamController.java` | `@PostMapping("/review")` |
| `TeamController.java` | `@GetMapping("/report")` |
| `TelegramController.java` | `@RequestMapping("/api/telegram")` |
| `TelegramController.java` | `@PostMapping("/set-group-chat")` |
| `TelegramController.java` | `@PostMapping("/send-group-summary")` |
| `TelegramController.java` | `@PostMapping("/send-deadline-alert")` |
| `TelegramController.java` | `@PostMapping("/send-reminders")` |
| `TelegramController.java` | `@PostMapping("/broadcast")` |
| `TelegramController.java` | `@PostMapping("/webhook")` |
| `TelegramController.java` | `@GetMapping("/webhook-info")` |
| `TelegramController.java` | `@PostMapping("/set-webhook")` |
| `TelegramController.java` | `@PostMapping("/delete-webhook")` |
| `TelemetryController.java` | `@RequestMapping("/api/telemetry")` |
| `TelemetryController.java` | `@PostMapping("/client-error")` |
| `UploadController.java` | `@RequestMapping("/api/upload")` |
| `UploadController.java` | `@PostMapping("/poster")` |
| `UserController.java` | `@RequestMapping("/api")` |
| `UserController.java` | `@GetMapping("/users")` |
| `UserController.java` | `@GetMapping("/my-class")` |
| `UserController.java` | `@PatchMapping("/users/{id}/coordinator")` |
| `UserController.java` | `@PatchMapping("/users/{id}/reset-password")` |
| `UserController.java` | `@PostMapping("/users")` |
| `UserController.java` | `@PostMapping("/students/bulk")` |
| `UserController.java` | `@DeleteMapping("/users/{id}")` |
| `UserController.java` | `@GetMapping("/advisor/pending-students")` |
| `UserController.java` | `@PostMapping("/advisor/pending-students/{id}/approve")` |
| `UserController.java` | `@PostMapping("/advisor/pending-students/{id}/reject")` |
| `UserSettingsController.java` | `@RequestMapping("/api")` |
| `UserSettingsController.java` | `@PutMapping("/settings/change-password")` |
| `UserSettingsController.java` | `@PutMapping("/settings/profile")` |
| `UserSettingsController.java` | `@PostMapping("/student/link-telegram")` |
| `UserSettingsController.java` | `@DeleteMapping("/student/unlink-telegram")` |
| `UserSettingsController.java` | `@PostMapping("/telegram/test")` |

Total controllers: **27** | Total mapped handler annotations: **193**
