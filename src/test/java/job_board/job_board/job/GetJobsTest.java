package job_board.job_board.job;


import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;

import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.application.usecases.GetJobs;

import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class GetJobsTest {
    private final JobRepository jobRepository =new InMemoryJobRepository();
    private final GetJobs useCase = new GetJobs(jobRepository);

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



    @BeforeEach
    void setUp() {

        jobRepository.clear();
        jobs.forEach(jobRepository::save);

    }


    @Test
    void shouldGetJobs() {
        var response = useCase.execute(null,0,10);
        assertThat(response.content()).isNotNull();

    }


}
