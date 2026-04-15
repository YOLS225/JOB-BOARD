package job_board.job_board.job.infrastructure.web.dto;

import jakarta.validation.constraints.NotNull;
import job_board.job_board.core.domain.model.ApplicationStatus;

public record DecidateApplicationDTO(
        @NotNull ApplicationStatus status
) {
}
