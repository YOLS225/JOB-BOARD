package job_board.job_board.job.infrastructure.persistence;

import job_board.job_board.job.domain.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

interface JobJpaRepository extends JpaRepository<Job, String>, JpaSpecificationExecutor<Job> {
    Optional<Job> findByTitleAndCompany(String title, String company);
}
