package job_board.job_board.auth.application.ports;

import job_board.job_board.auth.domain.User;

import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findByEmail(String email);
    Optional<User> findById(String id);
    void clear();
}
