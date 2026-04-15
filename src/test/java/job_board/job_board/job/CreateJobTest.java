package job_board.job_board.job;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.application.usecases.CreateJob;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CreateJobTest {
    private final JobRepository jobRepository =new InMemoryJobRepository();
    private final CreateJob useCase = new CreateJob(jobRepository);

    @BeforeEach
    void setUp() {
        jobRepository.clear();
    }

    @Test
    void shouldCreateJob() {
        var response = useCase.execute("UX/UI designer",
                "GS2E",
                "Abidjan",
                120000,
                ContractType.INTERN,
                JobStatus.OPEN
        );

        assertThat(response.id()).isNotNull();
        assertThat(jobRepository.findById(response.id())).isPresent();
        assertThat(jobRepository.findByTitleAndCompany("UX/UI designer","GS2E")).isPresent();
    }


    @Test
    void shouldThrowWhenTitleAndCompanyAlreadyUsed() {
        useCase.execute("UX/UI designer",
                "GS2E",
                "Abidjan",
                120000,
                ContractType.INTERN,
                JobStatus.OPEN
        );

        assertThatThrownBy(() -> useCase.execute("UX/UI designer",
                "GS2E",
                "Abidjan",
                120000,
                ContractType.INTERN,
                JobStatus.OPEN
        ))
                .isInstanceOf(ConflictException.class);
    }

}
