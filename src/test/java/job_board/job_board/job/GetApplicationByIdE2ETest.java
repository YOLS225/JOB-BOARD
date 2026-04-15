package job_board.job_board.job;

import job_board.job_board.IntegrationTest;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GetApplicationByIdE2ETest extends IntegrationTest {

    @Autowired
    private JobRepository jobRepository;

    Job job = Job.builder()
            .id("123")
            .title("kipilo")
            .company("kipilo")
            .location("kipilo")
            .salary(12000)
            .contractType(ContractType.FULL_TIME)
            .status(JobStatus.OPEN)
            .build();

    private String token;

    @BeforeEach
    void setUp() throws Exception {
        jobRepository.clear();
        jobRepository.save(job);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldGetJob() throws Exception {
        mockMvc.perform(get("/jobs/" + job.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("123"))
                .andExpect(jsonPath("$.title").value("kipilo"))
                .andExpect(jsonPath("$.company").value("kipilo"))
                .andExpect(jsonPath("$.location").value("kipilo"));
    }

    @Test
    void shouldReturn404WhenJobIsNotFound() throws Exception {
        mockMvc.perform(get("/jobs/id-inexistant")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }

}