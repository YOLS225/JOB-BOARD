package job_board.job_board.job.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;

public record JobDTO(
        @NotBlank String title,
        @NotBlank String company,
        @NotBlank String location,
        @NotNull Integer salary,
        @NotNull ContractType contractType,
        @NotNull JobStatus status
) {
}
