package job_board.job_board.auth.infrastructure.persistence;

import job_board.job_board.auth.application.ports.RefreshTokenRepository;
import job_board.job_board.auth.domain.RefreshToken;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Primary
@RequiredArgsConstructor
public class SQLRefreshTokenRepository implements RefreshTokenRepository {

    private final RefreshTokenJpaRepository jpa;

    @Override
    public void save(RefreshToken token) {
        jpa.save(token);
    }

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return jpa.findById(token);
    }

    @Override
    public void deleteByToken(String token) {
        jpa.deleteById(token);
    }

    @Override
    public void clear() {
        jpa.deleteAll();
    }
}
