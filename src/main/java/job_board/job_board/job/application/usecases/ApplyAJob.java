package job_board.job_board.job.application.usecases;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.web.viewmodel.JobResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApplyAJob {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public JobResponse execute(String jobId, String candidateName, String candidateEmail) {

        var job = jobRepository.findById(jobId)
                .orElseThrow(() -> new NotFoundException("Job"));

        if (job.getStatus() == JobStatus.CLOSED) {
            throw new ConflictException("Impossible de postuler à une offre clôturée !");
        }

        if (applicationRepository.findByCandidateEmailAndJobId(candidateEmail, jobId).isPresent()) {
            throw new ConflictException("Vous avez déjà postulé à cette offre !");
        }

        var app = Application.builder()
                .id(UUID.randomUUID().toString())
                .jobId(jobId)
                .candidateName(candidateName)
                .candidateEmail(candidateEmail)
                .status(ApplicationStatus.PENDING)
                .build();

        applicationRepository.save(app);

        return new JobResponse(app.getId(), true, "Votre candidature a été soumise avec succès !");
    }
}
