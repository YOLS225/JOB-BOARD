package job_board.job_board.auth.infrastructure.persistence;

import job_board.job_board.auth.domain.User;
import org.springframework.data.repository.CrudRepository;


import java.util.Optional;

interface UserJpaRepository extends CrudRepository<User, String> {
    Optional<User> findByEmail(String email);
}
