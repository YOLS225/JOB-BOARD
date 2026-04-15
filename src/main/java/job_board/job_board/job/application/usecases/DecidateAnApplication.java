package job_board.job_board.job.application.usecases;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.infrastructure.web.viewmodel.JobResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DecidateAnApplication {
    private final ApplicationRepository applicationRepository;

    public JobResponse execute(String id, ApplicationStatus status) {

        var app = applicationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Application"));

        if (app.getStatus() != ApplicationStatus.PENDING) {
            throw new ConflictException("Cette candidature a déjà été traitée !");
        }

        app.setStatus(status);
        applicationRepository.save(app);

        return new JobResponse(app.getId(), true, "Opération effectuée avec succès !");
    }
}
