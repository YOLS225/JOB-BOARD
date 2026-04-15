package job_board.job_board.job;

import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.application.usecases.GetApplicationById;
import job_board.job_board.job.application.usecases.GetJobById;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.persistence.InMemoryApplicationRepository;
import job_board.job_board.job.infrastructure.persistence.InMemoryJobRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class GetApplicationByIdTest {
    private final ApplicationRepository applicationRepository =new InMemoryApplicationRepository();
    private final GetApplicationById useCase = new GetApplicationById(applicationRepository);

    Application application = Application.builder()
            .id("123")
            .jobId("123")
            .candidateName("kipilo")
            .candidateEmail("kipilo@fan.ci")
            .status(ApplicationStatus.PENDING)
            .build();

    @BeforeEach
    void setUp() {
        applicationRepository.clear();
        applicationRepository.save(application);
    }


    @Test
    void shouldGetApplication() {
        var response = useCase.execute("123");

        assertThat(response).isNotNull();
        assertThat(applicationRepository.findById(response.getId())).isPresent();

    }


    @Test
    void shouldThrowWhenApplicationIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("124"))
                .isInstanceOf(NotFoundException.class);
    }

}
