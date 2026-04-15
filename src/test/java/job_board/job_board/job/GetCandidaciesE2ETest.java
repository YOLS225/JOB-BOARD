package job_board.job_board.job;

import job_board.job_board.IntegrationTest;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.domain.Job;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GetCandidaciesE2ETest extends IntegrationTest {

    @Autowired
    private ApplicationRepository applicationRepository;


    List<Application> apps = List.of(
            Application.builder()
                    .id("1")
                    .jobId("123")
                    .candidateName("kipilo mazuma")
                    .candidateEmail("mazuma@fan.ci")
                    .status(ApplicationStatus.PENDING)
                    .build(),
            Application.builder()
                    .id("2")
                    .jobId("123")
                    .candidateName("samuel lasm")
                    .candidateEmail("samuel@fan.ci")
                    .status(ApplicationStatus.ACCEPTED)
                    .build(),
            Application.builder()
                    .id("3")
                    .jobId("123")
                    .candidateName("yoann lasm")
                    .candidateEmail("yoann@fan.ci")
                    .status(ApplicationStatus.REJECTED)
                    .build(),
            Application.builder()
                    .id("4")
                    .jobId("123")
                    .candidateName("sede sem")
                    .candidateEmail("sede@fan.ci")
                    .status(ApplicationStatus.ACCEPTED)
                    .build()
    );

    PageResponse<Application> list = new PageResponse<>(
            apps,
            1,
            10,
            apps.size(),
            3
    );

    private String token;

    @BeforeEach
    void setUp() throws Exception {
        applicationRepository.clear();
        apps.forEach(applicationRepository::save);
        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldGetCandidacies() throws Exception {
        mockMvc.perform(get("/jobs/applications"+"?"+list.page()+"&"+list.size())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void shouldGetCandidaciesByJobId() throws Exception {
        mockMvc.perform(get("/jobs/123/applications")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(4));
    }

    @Test
    void shouldReturnEmptyWhenJobHasNoApplications() throws Exception {
        mockMvc.perform(get("/jobs/job-inexistant/applications")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(0));
    }
}