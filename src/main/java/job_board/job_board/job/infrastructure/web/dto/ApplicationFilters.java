package job_board.job_board.job.infrastructure.web.dto;

import job_board.job_board.core.domain.model.ApplicationStatus;

public record ApplicationFilters(
        String candidateName,
        String candidateEmail,
        ApplicationStatus status
) {}