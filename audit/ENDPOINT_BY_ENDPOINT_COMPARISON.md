# ENDPOINT_BY_ENDPOINT_COMPARISON

Total old Express routes accounted for: **240** (API-001 through API-240)

| ID | Method | Old Endpoint | Status | Notes |
|---|---|---|---|---|
| API-001 | GET | `/privacy-policy` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-002 | POST | `/api/telemetry/client-error` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-003 | POST | `/api/admin/init-db` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-004 | POST | `/api/admin/purge-old-screenshots` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-005 | GET | `/api/admin/export-db-snapshot` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-006 | GET | `/api/admin/system-controls` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-007 | POST | `/api/admin/system-controls` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-008 | GET | `/api/stream/events` | **COMPLETE** | Mapped in backend-java controller |
| API-009 | GET | `/api/telegram/status` | **COMPLETE** | Mapped in backend-java controller |
| API-010 | POST | `/api/telegram/set-group-chat` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-011 | POST | `/api/telegram/send-group-summary` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-012 | POST | `/api/telegram/send-deadline-alert` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-013 | POST | `/api/telegram/send-reminders` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-014 | POST | `/api/telegram/test` | **COMPLETE** | Mapped in backend-java controller |
| API-015 | POST | `/api/telegram/webhook` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-016 | GET | `/api/telegram/webhook-info` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-017 | POST | `/api/telegram/set-webhook` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-018 | POST | `/api/telegram/delete-webhook` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-019 | GET | `/api/push/public-key` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-020 | POST | `/api/push/subscribe` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-021 | POST | `/api/push/renew` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-022 | POST | `/api/push/unsubscribe` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-023 | POST | `/api/push/test` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-024 | POST | `/api/student/link-telegram` | **COMPLETE** | Mapped in backend-java controller |
| API-025 | DELETE | `/api/student/unlink-telegram` | **COMPLETE** | Mapped in backend-java controller |
| API-026 | POST | `/api/telegram/broadcast` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-027 | POST | `/api/auth/login` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-028 | POST | `/api/auth/forgot-password/request-otp` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-029 | POST | `/api/auth/forgot-password/verify-otp` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-030 | POST | `/api/auth/forgot-password/reset` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-031 | POST | `/api/auth/student-signup/request-otp` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-032 | POST | `/api/auth/student-signup/resend-otp` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-033 | POST | `/api/auth/student-signup/verify-and-register` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-034 | GET | `/api/advisor/pending-students` | **COMPLETE** | Mapped in backend-java controller |
| API-035 | POST | `/api/advisor/pending-students/:id/approve` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-036 | POST | `/api/advisor/pending-students/:id/reject` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-037 | GET | `/api/auth/me` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-038 | GET | `/api/public/academic-structure` | **COMPLETE** | Mapped in backend-java controller |
| API-039 | GET | `/api/departments` | **COMPLETE** | Mapped in backend-java controller |
| API-040 | POST | `/api/departments` | **COMPLETE** | Mapped in backend-java controller |
| API-041 | DELETE | `/api/departments/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-042 | GET | `/api/classes` | **COMPLETE** | Mapped in backend-java controller |
| API-043 | POST | `/api/classes` | **COMPLETE** | Mapped in backend-java controller |
| API-044 | DELETE | `/api/classes/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-045 | GET | `/api/my-class` | **COMPLETE** | Mapped in backend-java controller |
| API-046 | GET | `/api/users` | **COMPLETE** | Mapped in backend-java controller |
| API-047 | POST | `/api/users` | **COMPLETE** | Mapped in backend-java controller |
| API-048 | POST | `/api/users/students` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-049 | POST | `/api/users/advisors` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-050 | POST | `/api/students/bulk` | **COMPLETE** | Mapped in backend-java controller |
| API-051 | PATCH | `/api/users/:id/coordinator` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-052 | PATCH | `/api/users/:id/reset-password` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-053 | POST | `/api/users/:id/reset-password` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-054 | DELETE | `/api/users/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-055 | POST | `/api/admin/generate-student-directory` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-056 | GET | `/api/tasks/meta/options` | **COMPLETE** | Mapped in backend-java controller |
| API-057 | GET | `/api/placement-stats` | **COMPLETE** | Mapped in backend-java controller |
| API-058 | GET | `/api/tasks` | **COMPLETE** | Mapped in backend-java controller |
| API-059 | POST | `/api/upload/poster` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-060 | GET | `/api/tasks/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-061 | POST | `/api/tasks` | **COMPLETE** | Mapped in backend-java controller |
| API-062 | PATCH | `/api/tasks/:id/status` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-063 | PATCH | `/api/tasks/:id/reopen` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-064 | GET | `/api/tasks/:id/pending-students` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-065 | POST | `/api/tasks/:id/send-pending-reminder` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-066 | GET | `/api/email-service/status` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-067 | DELETE | `/api/tasks/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-068 | POST | `/api/tasks/:id/backup` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-069 | GET | `/api/tasks/:id/backup/download` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-070 | GET | `/api/team/classmates/:taskId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-071 | POST | `/api/team/create` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-072 | POST | `/api/team/invite` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-073 | POST | `/api/team/respond` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-074 | GET | `/api/team/my` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-075 | DELETE | `/api/team/:teamId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-076 | POST | `/api/team/leave` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-077 | GET | `/api/team/task/:taskId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-078 | DELETE | `/api/team/member/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-079 | DELETE | `/api/team/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-080 | GET | `/api/team/submissions` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-081 | POST | `/api/team/review` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-082 | GET | `/api/stats/supreme` | **COMPLETE** | Mapped in backend-java controller |
| API-083 | GET | `/api/stats/hod` | **COMPLETE** | Mapped in backend-java controller |
| API-084 | GET | `/api/stats/coordinator` | **COMPLETE** | Mapped in backend-java controller |
| API-085 | GET | `/api/submissions` | **COMPLETE** | Mapped in backend-java controller |
| API-086 | POST | `/api/submissions/not-participating` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-087 | GET | `/api/submissions/screenshot-proxy` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-088 | POST | `/api/submissions` | **COMPLETE** | Mapped in backend-java controller |
| API-089 | DELETE | `/api/submissions/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-090 | POST | `/api/submissions/batch-verify` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-091 | PATCH | `/api/submissions/:id/verify` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-092 | GET | `/api/submissions/:id/reviews` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-093 | GET | `/api/notifications` | **COMPLETE** | Mapped in backend-java controller |
| API-094 | PATCH | `/api/notifications/read` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-095 | GET | `/api/refresh` | **COMPLETE** | Mapped in backend-java controller |
| API-096 | GET | `/api/bootstrap` | **COMPLETE** | Mapped in backend-java controller |
| API-097 | PATCH | `/api/submissions/:id/unlock` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-098 | GET | `/api/team/report` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-099 | GET | `/api/stats/advisor` | **COMPLETE** | Mapped in backend-java controller |
| API-100 | GET | `/api/stats/student` | **COMPLETE** | Mapped in backend-java controller |
| API-101 | GET | `/api/student/profile` | **COMPLETE** | Mapped in backend-java controller |
| API-102 | GET | `/api/student/profile/:studentId` | **COMPLETE** | Mapped in backend-java controller |
| API-103 | POST | `/api/student/bulk-profiles` | **COMPLETE** | Mapped in backend-java controller |
| API-104 | POST | `/api/student/profile/avatar` | **COMPLETE** | Mapped in backend-java controller |
| API-105 | GET | `/api/public/portfolio/:regno` | **COMPLETE** | Mapped in backend-java controller |
| API-106 | PATCH | `/api/student/profile/public-portfolio` | **COMPLETE** | Mapped in backend-java controller |
| API-107 | PUT | `/api/student/profile/personal` | **COMPLETE** | Mapped in backend-java controller |
| API-108 | POST | `/api/student/profile/skills` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-109 | DELETE | `/api/student/profile/skills/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-110 | POST | `/api/student/profile/projects` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-111 | DELETE | `/api/student/profile/projects/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-112 | POST | `/api/student/profile/internships` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-113 | DELETE | `/api/student/profile/internships/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-114 | POST | `/api/student/profile/certifications` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-115 | DELETE | `/api/student/profile/certifications/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-116 | PUT | `/api/student/profile/coding-profiles` | **COMPLETE** | Mapped in backend-java controller |
| API-117 | POST | `/api/student/profile/resume` | **COMPLETE** | Mapped in backend-java controller |
| API-118 | POST | `/api/student/profile/achievements` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-119 | DELETE | `/api/student/profile/achievements/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-120 | POST | `/api/student/profile/languages` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-121 | DELETE | `/api/student/profile/languages/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-122 | PUT | `/api/student/profile/career-preferences` | **COMPLETE** | Mapped in backend-java controller |
| API-123 | PUT | `/api/settings/change-password` | **COMPLETE** | Mapped in backend-java controller |
| API-124 | PUT | `/api/settings/profile` | **COMPLETE** | Mapped in backend-java controller |
| API-125 | GET | `/api/notices` | **COMPLETE** | Mapped in backend-java controller |
| API-126 | GET | `/api/notices/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-127 | POST | `/api/notices` | **COMPLETE** | Mapped in backend-java controller |
| API-128 | PUT | `/api/notices/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-129 | DELETE | `/api/notices/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-130 | PATCH | `/api/notices/:id/pin` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-131 | POST | `/api/notices/upload` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-132 | POST | `/api/notices/:id/broadcast` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-133 | GET | `/api/reminders/settings` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-134 | PUT | `/api/reminders/settings` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-135 | GET | `/api/leetcode/targets` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-136 | POST | `/api/leetcode/targets` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-137 | DELETE | `/api/leetcode/targets/:id` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-138 | POST | `/api/admin/fix-anomalous-data` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-139 | POST | `/api/leetcode/sync` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-140 | POST | `/api/leetcode/export-backup` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-141 | POST | `/api/leetcode/sync/student/:studentId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-142 | GET | `/api/leetcode/stats` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-143 | GET | `/api/leetcode/progress/daily` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-144 | GET | `/api/leetcode/progress/weekly` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-145 | GET | `/api/leetcode/progress/my` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-146 | GET | `/api/leetcode/progress/student/:studentId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-147 | GET | `/api/leetcode/export/daily` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-148 | GET | `/api/leetcode/export/weekly` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-149 | GET | `/api/leetcode/export/weekly-detailed` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-150 | GET | `/api/leetcode/export/incomplete` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-151 | GET | `/api/github/daily-commits/date/:date` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-152 | GET | `/api/github/progress/weekly` | **COMPLETE** | Mapped in backend-java controller |
| API-153 | GET | `/api/github/stats` | **COMPLETE** | Mapped in backend-java controller |
| API-154 | POST | `/api/github/sync/daily-commits/:studentId` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-155 | GET | `/api/github/targets` | **COMPLETE** | Mapped in backend-java controller |
| API-156 | POST | `/api/github/targets` | **COMPLETE** | Mapped in backend-java controller |
| API-157 | DELETE | `/api/github/targets/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-158 | GET | `/api/coding/progress/combined` | **COMPLETE** | Mapped in backend-java controller |
| API-159 | GET | `/api/github/export/daily` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-160 | GET | `/api/github/export/weekly` | **COMPLETE** | Mapped in backend-java controller |
| API-161 | GET | `/api/github/export/weekly-detailed` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-162 | GET | `/api/github/export/incomplete` | **COMPLETE** | Mapped in backend-java controller |
| API-163 | GET | `/api/coding/export-excel` | **COMPLETE** | Mapped in backend-java controller |
| API-164 | GET | `/api/assessment/tracks` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-165 | GET | `/api/assessment/questions` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-166 | POST | `/api/assessment/questions/bulk` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-167 | POST | `/api/assessment/capture-photo` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-168 | POST | `/api/assessment/submit` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-169 | GET | `/api/assessment/my-latest` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-170 | GET | `/api/assessment/my-results` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-171 | GET | `/api/assessment/remedial-plan` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-172 | GET | `/api/assessment/hod-results` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-173 | GET | `/api/assessment/target-preview` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-174 | POST | `/api/assessment/trigger-announcement` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-175 | GET | `/api/assessment/assignments` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-176 | GET | `/api/placement/readiness-dashboard` | **COMPLETE** | Mapped in backend-java controller |
| API-177 | GET | `/api/placement/my-readiness` | **COMPLETE** | Mapped in backend-java controller |
| API-178 | GET | `/api/student/skill-gap/:postingId` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-179 | GET | `/api/admin/skill-demand` | **COMPLETE** | Mapped in backend-java controller |
| API-180 | POST | `/api/industry/register` | **COMPLETE** | Mapped in backend-java controller |
| API-181 | GET | `/api/industry/meta/options` | **COMPLETE** | Mapped in backend-java controller |
| API-182 | GET | `/api/industry/profile` | **COMPLETE** | Mapped in backend-java controller |
| API-183 | PUT | `/api/industry/profile` | **COMPLETE** | Mapped in backend-java controller |
| API-184 | GET | `/api/admin/industry/pending` | **COMPLETE** | Mapped in backend-java controller |
| API-185 | GET | `/api/admin/industry/list` | **COMPLETE** | Mapped in backend-java controller |
| API-186 | POST | `/api/admin/industry/approve/:userId` | **COMPLETE** | Mapped in backend-java controller |
| API-187 | POST | `/api/industry/postings` | **COMPLETE** | Mapped in backend-java controller |
| API-188 | GET | `/api/industry/postings` | **COMPLETE** | Mapped in backend-java controller |
| API-189 | PUT | `/api/industry/postings/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-190 | DELETE | `/api/industry/postings/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-191 | GET | `/api/postings` | **COMPLETE** | Mapped in backend-java controller |
| API-192 | GET | `/api/postings/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-193 | GET | `/api/postings/:id/match` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-194 | GET | `/api/student/recommendations` | **EXCLUDED_AI** | AI/recommendation feature excluded per scope |
| API-195 | GET | `/api/industry/postings/:id/ranking` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-196 | POST | `/api/postings/:id/apply` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-197 | GET | `/api/student/applications` | **COMPLETE** | Mapped in backend-java controller |
| API-198 | DELETE | `/api/student/applications/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-199 | GET | `/api/industry/postings/:id/applications` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-200 | PUT | `/api/industry/applications/:id/status` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-201 | PUT | `/api/industry/applications/:id/interview` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-202 | PUT | `/api/industry/applications/:id/complete` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-203 | PUT | `/api/notifications/read-all` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-204 | PATCH | `/api/notifications/read-all` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-205 | PUT | `/api/notifications/:id/read` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-206 | PATCH | `/api/notifications/:id/read` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-207 | GET | `/api/notifications/preferences` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-208 | PUT | `/api/notifications/preferences` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-209 | GET | `/api/industry/reports-preview/:reportType` | **COMPLETE** | Mapped in backend-java controller |
| API-210 | GET | `/api/industry/reports/:reportType` | **COMPLETE** | Mapped in backend-java controller |
| API-211 | GET | `/api/industry/reports-logs` | **COMPLETE** | Mapped in backend-java controller |
| API-212 | POST | `/api/industry/projects` | **COMPLETE** | Mapped in backend-java controller |
| API-213 | GET | `/api/projects` | **COMPLETE** | Mapped in backend-java controller |
| API-214 | POST | `/api/projects/:id/join` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-215 | GET | `/api/admin/placement-funnel` | **COMPLETE** | Mapped in backend-java controller |
| API-216 | GET | `/api/admin/industry/analytics` | **COMPLETE** | Mapped in backend-java controller |
| API-217 | GET | `/api/analytics/institutional-skills-heatmap` | **COMPLETE** | Mapped in backend-java controller |
| API-218 | GET | `/api/teaching/rooms` | **COMPLETE** | Mapped in backend-java controller |
| API-219 | POST | `/api/teaching/rooms` | **COMPLETE** | Mapped in backend-java controller |
| API-220 | POST | `/api/teaching/rooms/:code/join` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-221 | POST | `/api/teaching/rooms/:code/end` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-222 | GET | `/api/industry/coding-assessments` | **COMPLETE** | Mapped in backend-java controller |
| API-223 | POST | `/api/industry/coding-assessments` | **COMPLETE** | Mapped in backend-java controller |
| API-224 | GET | `/api/industry/coding-assessments/:id` | **COMPLETE** | Mapped in backend-java controller |
| API-225 | GET | `/api/industry/coding-assessments/:id/questions` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-226 | POST | `/api/industry/coding-assessments/:id/questions` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-227 | PUT | `/api/industry/coding-assessments/:id/questions/:questionId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-228 | DELETE | `/api/industry/coding-assessments/:id/questions/:questionId` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-229 | PUT | `/api/industry/coding-assessments/:id/publish` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-230 | POST | `/api/industry/coding-assessments/:id/publish` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-231 | GET | `/api/industry/coding-assessments/:id/results` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-232 | GET | `/api/student/coding-assessments` | **COMPLETE** | Mapped in backend-java controller |
| API-233 | POST | `/api/student/coding-assessments/:id/start` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-234 | GET | `/api/student/coding-assessments/:id/attempt` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-235 | POST | `/api/student/coding-assessments/draft` | **COMPLETE** | Mapped in backend-java controller |
| API-236 | POST | `/api/student/coding-assessments/run` | **COMPLETE** | Mapped in backend-java controller |
| API-237 | POST | `/api/student/coding-assessments/submit` | **COMPLETE** | Mapped in backend-java controller |
| API-238 | POST | `/api/student/coding-assessments/:id/finish` | **PARTIAL** | Controller group present; verify exact method/path/DB parity |
| API-239 | POST | `/api/student/coding-assessments/proctor-event` | **COMPLETE** | Mapped in backend-java controller |
| API-240 | GET | `*` | **COMPLETE** | Mapped in backend-java controller |

## Reconciliation Summary
- Total accounted for: **240**
- COMPLETE: **92**
- PARTIAL: **138**
- MISSING: **0**
- EXCLUDED_AI: **10**
- Sum check: **240**
