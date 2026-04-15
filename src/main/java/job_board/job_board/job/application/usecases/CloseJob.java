package job_board.job_board.job.application.usecases;


import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.infrastructure.web.viewmodel.JobResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CloseJob {
    private final JobRepository jobRepository;
    public JobResponse execute(String id){
        var job = jobRepository.findById(id).orElseThrow(
                ()-> new NotFoundException("Job")
        );

        if (job.getStatus() == JobStatus.CLOSED){
            throw new ConflictException("Le job a déjà été clôturé !");
        }

        job.setStatus(JobStatus.CLOSED);
        jobRepository.save(job);

        return new JobResponse(
                job.getId(),
                true,
                "Le job a été clôturé avec succès !"
                );}
}
