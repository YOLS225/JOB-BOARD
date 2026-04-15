package job_board.job_board.job.application.ports;

import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.JobFilters;

import java.util.Optional;

public interface JobRepository {
    void save(Job job);
    Optional<Job> findById(String id);
    Optional<Job> findByTitleAndCompany(String title, String company);
    PageResponse<Job> findAll(JobFilters filters, int page, int size);
    void clear();
}
