package job_board.job_board.job;

import job_board.job_board.IntegrationTest;

import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.infrastructure.web.dto.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CreateJobE2ETest extends IntegrationTest {

    @Autowired
    private JobRepository jobRepository;

    private String token;

    @BeforeEach
    void setUp() throws Exception {
        jobRepository.clear();
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldRegisterAUser() throws Exception {
        var dto = new JobDTO(
                "UX/UI designer",
                "GS2E",
                "Abidjan",
                120000,
                ContractType.INTERN,
                JobStatus.OPEN);

        mockMvc.perform(post("/jobs")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void shouldReturn409WhenEmailAlreadyUsed() throws Exception {
        var dto = new JobDTO(
                "UX/UI designer",
                "GS2E",
                "Abidjan",
                120000,
                ContractType.INTERN,
                JobStatus.OPEN);


        mockMvc.perform(post("/jobs")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());


        mockMvc.perform(post("/jobs")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }
}
