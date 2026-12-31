package com.vsbec.itvault.security;

import com.vsbec.itvault.config.SecurityConfig;
import com.vsbec.itvault.controller.HealthAndStatsController;
import com.vsbec.itvault.integration.Judge0Service;
import com.vsbec.itvault.integration.TelegramService;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HealthAndStatsController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class})
class SecurityRbacMockMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtTokenProvider jwtTokenProvider;

    @MockitoBean
    private UserRepository userRepository;

    @MockitoBean
    private TaskRepository taskRepository;

    @MockitoBean
    private TaskSubmissionRepository submissionRepository;

    @MockitoBean
    private TelegramService telegramService;

    @MockitoBean
    private Judge0Service judge0Service;

    @Test
    void healthEndpointIsPublic() throws Exception {
        when(telegramService.isConfigured()).thenReturn(false);
        when(judge0Service.isConfigured()).thenReturn(false);

        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void statsEndpointsRejectUnauthenticatedRequests() throws Exception {
        mockMvc.perform(get("/api/stats/supreme")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/hod")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/advisor")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/coordinator")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "STUDENT")
    void studentCannotAccessAnyStatsEndpoint() throws Exception {
        mockMvc.perform(get("/api/stats/supreme")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/hod")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/advisor")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/coordinator")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "COORDINATOR")
    void coordinatorCanOnlyAccessCoordinatorStats() throws Exception {
        mockMvc.perform(get("/api/stats/coordinator")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/advisor")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/hod")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/supreme")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "CLASS_ADVISOR")
    void advisorCanAccessAdvisorAndCoordinatorStats() throws Exception {
        mockMvc.perform(get("/api/stats/coordinator")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/advisor")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/hod")).andExpect(status().isForbidden());
        mockMvc.perform(get("/api/stats/supreme")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "HOD")
    void hodCanAccessHodAdvisorAndCoordinatorStats() throws Exception {
        mockMvc.perform(get("/api/stats/coordinator")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/advisor")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/hod")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/supreme")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "SUPREME_ADMIN")
    void supremeAdminCanAccessAllStatsEndpoints() throws Exception {
        mockMvc.perform(get("/api/stats/coordinator")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/advisor")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/hod")).andExpect(status().isOk());
        mockMvc.perform(get("/api/stats/supreme")).andExpect(status().isOk());
    }
}
