package job_board.job_board.auth.infrastructure.persistence;

import job_board.job_board.auth.domain.RefreshToken;
import org.springframework.data.repository.CrudRepository;

interface RefreshTokenJpaRepository extends CrudRepository<RefreshToken, String> {
}
