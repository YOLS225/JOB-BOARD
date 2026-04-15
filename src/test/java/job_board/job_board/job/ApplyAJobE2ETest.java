package job_board.job_board.job;

import job_board.job_board.IntegrationTest;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.ApplicationDTO;
import job_board.job_board.job.infrastructure.web.dto.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ApplyAJobE2ETest extends IntegrationTest {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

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
        applicationRepository.clear();

        token = getToken("test@board.fr", "password123");
    }

    @Test
    void shouldApllyAJob() throws Exception {
        var dto = new ApplicationDTO("UX/UI designer", "candidat@gs2e.fr");

        mockMvc.perform(post("/jobs/"+job.getId()+"/applications")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void shouldReturn409WhenTheCandidateIsAlreadyApply() throws Exception {
        var dto = new ApplicationDTO("UX/UI designer", "candidat@gs2e.fr");


        mockMvc.perform(post("/jobs/"+job.getId()+"/applications")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());


        mockMvc.perform(post("/jobs/"+job.getId()+"/applications")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict());
    }
}
