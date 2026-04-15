package job_board.job_board.job.infrastructure.web.dto;

import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;

public record JobFilters(
        ContractType contractType,
        String location,
        Integer minSalary,
        JobStatus status
) {}