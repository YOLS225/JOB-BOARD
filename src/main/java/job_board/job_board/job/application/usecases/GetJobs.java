package job_board.job_board.job.application.usecases;

import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.JobFilters;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetJobs {
    private final JobRepository jobRepository;

    public PageResponse<Job> execute (JobFilters filters, int page,int size){
        return jobRepository.findAll(filters,page,size);
    }
}
