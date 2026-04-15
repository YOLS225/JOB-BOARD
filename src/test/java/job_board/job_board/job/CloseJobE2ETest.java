package job_board.job_board.job;

import job_board.job_board.IntegrationTest;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CloseJobE2ETest extends IntegrationTest {

    @Autowired
    private JobRepository jobRepository;

    private String token;


    Job job = Job.builder()
            .id("123")
            .title("kipilo")
            .company("kipilo")
            .location("kipilo")
            .salary(12000)
            .contractType(ContractType.FULL_TIME)
            .status(JobStatus.OPEN)
            .build();

    @BeforeEach
    void setUp() throws Exception {
        jobRepository.clear();
        jobRepository.save(job);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldCloseAJob() throws Exception {
        mockMvc.perform(patch("/jobs/" + job.getId() + "/close")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn404WhenJobIsNotFound() throws Exception {
        mockMvc.perform(patch("/jobs/id-inexistant/close")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn409WhenJobIsAlreadyClosed() throws Exception {
        mockMvc.perform(patch("/jobs/" + job.getId() + "/close")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());

        mockMvc.perform(patch("/jobs/" + job.getId() + "/close")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isConflict());
    }
}
