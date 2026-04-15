package job_board.job_board.job.infrastructure.persistence;

import job_board.job_board.job.domain.Application;
import job_board.job_board.job.domain.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

interface ApplicationJpaRepository extends JpaRepository<Application, String>, JpaSpecificationExecutor<Application> {
    Optional<Application> findByCandidateEmailAndJobId(String candidateEmail, String jobId);

}
