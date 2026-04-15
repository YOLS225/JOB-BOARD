package job_board.job_board.auth.infrastructure.persistence;

import job_board.job_board.auth.application.ports.UserRepository;
import job_board.job_board.auth.domain.User;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
@Primary
public class SQLUserRepository implements UserRepository {

    private final UserJpaRepository jpa;

    public SQLUserRepository(UserJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(User user) {
        jpa.save(user);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpa.findByEmail(email);
    }

    @Override
    public Optional<User> findById(String id) {
        return jpa.findById(id);
    }

    @Override
    public void clear() {
        jpa.deleteAll();
    }
}
