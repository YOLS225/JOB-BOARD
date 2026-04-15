package job_board.job_board.job.application.usecases;

import job_board.job_board.core.domain.exceptions.NotFoundException;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.domain.Job;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetApplicationById {
    private final ApplicationRepository applicationRepository;

    public Application execute (String id){
        return applicationRepository.findById(id).orElseThrow(
                ()-> new NotFoundException("Application"));
    }
}
