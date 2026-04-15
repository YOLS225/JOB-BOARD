package job_board.job_board.job.application.usecases;

import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.web.dto.ApplicationFilters;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class GetCandidacies {
    private final ApplicationRepository applicationRepository;

    public PageResponse<Application> execute(ApplicationFilters filters, int page,int size){
        return applicationRepository.findAll(filters, page, size);
    }
}
