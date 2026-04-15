package job_board.job_board.job.application.usecases;

import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.web.dto.ApplicationFilters;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetApplicationsByJobId {
    private final ApplicationRepository applicationRepository;

    public PageResponse<Application> execute(String jobId, ApplicationFilters filters, int page, int size) {
        return applicationRepository.findAllByJobId(jobId, filters, page, size);
    }
}
