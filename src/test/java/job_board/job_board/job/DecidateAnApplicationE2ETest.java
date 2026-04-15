package job_board.job_board.job;

import job_board.job_board.IntegrationTest;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.web.dto.DecidateApplicationDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class DecidateAnApplicationE2ETest extends IntegrationTest {

    @Autowired
    private ApplicationRepository applicationRepository;

    private String token;


    Application application = Application.builder()
            .id("123")
            .jobId("123")
            .candidateName("kipilo")
            .candidateEmail("kipilo@fan.ci")
            .status(ApplicationStatus.PENDING)
            .build();

    @BeforeEach
    void setUp() throws Exception {
        applicationRepository.clear();
        applicationRepository.save(application);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldDecidateAnApplication() throws Exception {
        var dto = new DecidateApplicationDTO(ApplicationStatus.ACCEPTED);
        mockMvc.perform(patch("/jobs/applications/"+application.getId())
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturn404WhenApplicationIsNotFound() throws Exception {
        var dto = new DecidateApplicationDTO(ApplicationStatus.ACCEPTED);
        mockMvc.perform(patch("/jobs/applications/id-inexistant")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNotFound());
    }
}
