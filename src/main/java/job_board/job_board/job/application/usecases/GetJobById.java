package job_board.job_board.job.application.usecases;

import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetJobById {
    private final JobRepository jobRepository;

    public Job execute (String id){
        return jobRepository.findById(id).orElseThrow(
                ()-> new NotFoundException("Job"));
    }
}
