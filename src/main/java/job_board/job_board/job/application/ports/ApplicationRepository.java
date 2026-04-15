package job_board.job_board.job.application.ports;

import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.web.dto.ApplicationFilters;

import java.util.Optional;

public interface ApplicationRepository {
    void save(Application application);
    Optional<Application> findById(String id);
    Optional<Application> findByCandidateEmailAndJobId(String candidateEmail, String jobId);
    PageResponse<Application> findAll(ApplicationFilters filters, int page, int size);
    PageResponse<Application> findAllByJobId(String jobId, ApplicationFilters filters, int page, int size);
    void clear();
}
