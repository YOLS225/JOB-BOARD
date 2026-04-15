package job_board.job_board.job.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import job_board.job_board.core.domain.model.ContractType;
import job_board.job_board.core.domain.model.JobStatus;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @Column(name = "id", nullable = false)
    private String id;
    @Column(name = "title", nullable = false)
    private String title;
    @Column(name = "company", nullable = false)
    private String company;
    @Column(name = "location", nullable = false)
    private String location;
    @Column(name = "salary", nullable = false)
    private Integer salary;
    @Column(name = "contract_type", nullable = false)
    private ContractType contractType;
    @Column(name = "status", nullable = false)
    private JobStatus status;
}
