package job_board.job_board.job.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import job_board.job_board.core.domain.model.ApplicationStatus;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "applications")
public class Application {
    @Id
    @Column(name = "id", nullable = false)
    private String id;
    @Column(name = "job_id", nullable = false)
    private String jobId;
    @Column(name = "candidate_name", nullable = false)
    private String candidateName;
    @Column(name = "candidate_email", nullable = false)
    private String candidateEmail;
    @Column(name = "status", nullable = false)
    private ApplicationStatus status;
}
