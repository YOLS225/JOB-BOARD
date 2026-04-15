package job_board.job_board.job;


import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.application.usecases.GetCandidacies;
import job_board.job_board.job.application.usecases.GetJobs;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.persistence.InMemoryApplicationRepository;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class GetCandidaciesTest {
    private final JobRepository jobRepository =new InMemoryJobRepository();

    private final ApplicationRepository applicationRepository = new InMemoryApplicationRepository();
    private final GetCandidacies useCase = new GetCandidacies(applicationRepository);

    Job job = Job.builder()
            .id("123")
            .title("kipilo")
            .company("kipilo")
            .location("kipilo")
            .salary(12000)
            .contractType(ContractType.FULL_TIME)
            .status(JobStatus.OPEN)
            .build();


    List<Application> apps = List.of(
            Application.builder()
                    .jobId(job.getId())
                    .candidateName("kipilo mazuma")
                    .candidateEmail("mazuma@fan.ci")
                    .status(ApplicationStatus.PENDING)
                    .build(),
            Application.builder()
                    .jobId(job.getId())
                    .candidateName("samuel lasm")
                    .candidateEmail("samuel@fan.ci")
                    .status(ApplicationStatus.ACCEPTED)
                    .build(),
            Application.builder()
                    .jobId(job.getId())
                    .candidateName("yoann lasm")
                    .candidateEmail("yoann@fan.ci")
                    .status(ApplicationStatus.REJECTED)
                    .build(),
            Application.builder()
                    .jobId(job.getId())
                    .candidateName("sede sem")
                    .candidateEmail("sede@fan.ci")
                    .status(ApplicationStatus.ACCEPTED)
                    .build()
    );


    @BeforeEach
    void setUp() {

        jobRepository.clear();
        jobRepository.save(job);
        apps.forEach(applicationRepository::save);

    }


    @Test
    void shouldGetCandidacies() {
        var response = useCase.execute(null,0,10);
        assertThat(response.content()).isNotNull();

    }


}
