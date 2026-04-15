package job_board.job_board.job;

import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;

import job_board.job_board.job.application.usecases.GetJobById;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class GetJobByIdTest {
    private final JobRepository jobRepository =new InMemoryJobRepository();
    private final GetJobById useCase = new GetJobById(jobRepository);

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
    void setUp() {
        jobRepository.clear();
        jobRepository.save(job);
    }


    @Test
    void shouldGetJob() {
        var response = useCase.execute("123");

        assertThat(response).isNotNull();
        assertThat(jobRepository.findById(response.getId())).isPresent();

    }


    @Test
    void shouldThrowWhenJobIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("124"))
                .isInstanceOf(NotFoundException.class);
    }

}
