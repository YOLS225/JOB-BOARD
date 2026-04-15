package job_board.job_board.job;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.application.usecases.ApplyAJob;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.persistence.InMemoryApplicationRepository;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ApplyAJobTest {
    private final ApplicationRepository applicationRepository = new InMemoryApplicationRepository();
    private final JobRepository jobRepository = new InMemoryJobRepository();
    private final ApplyAJob useCase = new ApplyAJob(applicationRepository, jobRepository);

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
        applicationRepository.clear();
        jobRepository.clear();

        jobRepository.save(job);
    }

    @Test
    void shouldApplyAJob() {
        var response = useCase.execute(
                job.getId(),
                "Samuel",
                "samuel.tokfan@ci"
        );

        assertThat(response.id()).isNotNull();
        assertThat(applicationRepository.findById(response.id())).isPresent();
    }

    @Test
    void shouldThrowWhenJobIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("id-inexistant", "Samuel", "samuel@ci.fr"))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldThrowWhenJobIsClosed() {
        job.setStatus(JobStatus.CLOSED);

        assertThatThrownBy(() -> useCase.execute(job.getId(), "Samuel", "samuel@ci.fr"))
                .isInstanceOf(ConflictException.class);
    }

    @Test
    void shouldThrowWhenCandidateHasAlreadyApplied() {
        useCase.execute(job.getId(), "Samuel", "samuel@ci.fr");

        assertThatThrownBy(() -> useCase.execute(job.getId(), "Samuel", "samuel@ci.fr"))
                .isInstanceOf(ConflictException.class);
    }

}
