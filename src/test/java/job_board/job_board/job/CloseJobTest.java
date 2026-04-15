package job_board.job_board.job;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.application.usecases.CloseJob;
import job_board.job_board.job.application.usecases.CreateJob;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CloseJobTest {
    private final JobRepository jobRepository =new InMemoryJobRepository();
    private final CloseJob useCase = new CloseJob(jobRepository);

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
    void shouldCloseeJob() {
        var response = useCase.execute(job.getId());

        assertThat(response.id()).isNotNull();
        assertThat(jobRepository.findById(response.id())).isPresent();
    }


    @Test
    void shouldThrowWhenJobIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("124"))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldThrowWhenJobIsAlreadyClosed() {
        useCase.execute(job.getId());

        assertThatThrownBy(() -> useCase.execute(job.getId()))
                .isInstanceOf(ConflictException.class);
    }

}
