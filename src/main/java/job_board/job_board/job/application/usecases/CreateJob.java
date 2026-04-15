package job_board.job_board.job.application.usecases;

import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import job_board.job_board.core.infrastructure.web.viewmodel.IdResponse;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.viewmodel.JobResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateJob {

    private final JobRepository jobRepository;

    public JobResponse execute(String title,
                               String company,
                               String location,
                               Integer salary,
                               ContractType contractType,
                               JobStatus status
                              ) {
        if (jobRepository.findByTitleAndCompany(title, company).isPresent()) {
            throw new ConflictException("Job déjà crée pour cette entreprise !");
        }

       var job = Job.builder()
               .id(UUID.randomUUID().toString())
               .title(title)
               .company(company)
               .location(location)
               .salary(salary)
               .contractType(contractType)
               .status(status)
               .build();

        jobRepository.save(job);
        return new JobResponse(job.getId(), true,"Le job a été crée avec succès !");
    }
}