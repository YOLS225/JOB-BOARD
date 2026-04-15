package job_board.job_board.job;

import job_board.job_board.IntegrationTest;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GetJobsE2ETest extends IntegrationTest {

    @Autowired
    private JobRepository jobRepository;

    List<Job> jobs =List.of(
            Job.builder()
                    .id("123")
                    .title("kipilo")
                    .company("gs2e")
                    .location("kipilo")
                    .salary(12000)
                    .contractType(ContractType.FULL_TIME)
                    .status(JobStatus.OPEN)
                    .build(),
            Job.builder()
                    .id("345")
                    .title("tarte")
                    .company("ma2e")
                    .location("kipilo")
                    .salary(12000)
                    .contractType(ContractType.FULL_TIME)
                    .status(JobStatus.OPEN)
                    .build(),

            Job.builder()
                    .id("567")
                    .title("kipilo")
                    .company("st2i")
                    .location("kipilo")
                    .salary(12000)
                    .contractType(ContractType.FULL_TIME)
                    .status(JobStatus.OPEN)
                    .build(),

            Job.builder()
                    .id("789")
                    .title("kipilo")
                    .company("novatec")
                    .location("kipilo")
                    .salary(12000)
                    .contractType(ContractType.FULL_TIME)
                    .status(JobStatus.OPEN)
                    .build()
    );

    PageResponse<Job> jobList = new PageResponse<>(
            jobs,
            1,
            10,
            jobs.size(),
            3
    );

    private String token;

    @BeforeEach
    void setUp() throws Exception {
        jobRepository.clear();
        jobs.forEach(jobRepository::save);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldGetJobs() throws Exception {
        mockMvc.perform(get("/jobs"+"?"+jobList.page()+"&"+jobList.size())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }


}