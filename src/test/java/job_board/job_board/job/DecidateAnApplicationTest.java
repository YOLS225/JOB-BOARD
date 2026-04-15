package job_board.job_board.job;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.usecases.DecidateAnApplication;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.persistence.InMemoryApplicationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class DecidateAnApplicationTest {
    private final ApplicationRepository applicationRepository =new InMemoryApplicationRepository();
    private final DecidateAnApplication useCase = new DecidateAnApplication(applicationRepository);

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
    void shouldCloseeJob() {
        var response = useCase.execute(application.getId(),ApplicationStatus.REJECTED);

        assertThat(response.id()).isNotNull();
        assertThat(applicationRepository.findById(response.id())).isPresent();
    }


    @Test
    void shouldThrowWhenApplicationIsNotFound() {
        assertThatThrownBy(() -> useCase.execute("124", ApplicationStatus.REJECTED))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void shouldThrowWhenApplicationIsAlreadyReviewed() {
        useCase.execute(application.getId(), ApplicationStatus.ACCEPTED);

        assertThatThrownBy(() -> useCase.execute(application.getId(), ApplicationStatus.REJECTED))
                .isInstanceOf(ConflictException.class);
    }

}
