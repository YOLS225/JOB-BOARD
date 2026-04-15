package job_board.job_board.job.infrastructure.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ApplicationDTO(
        @NotBlank String candidateName,
        @NotBlank @Email String candidateEmail
) {
}
