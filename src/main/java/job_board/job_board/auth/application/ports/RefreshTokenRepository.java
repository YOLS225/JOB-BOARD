package job_board.job_board.auth.application.ports;

import job_board.job_board.auth.domain.RefreshToken;

import java.util.Optional;

public interface RefreshTokenRepository {
    void save(RefreshToken token);
    Optional<RefreshToken> findByToken(String token);
    void deleteByToken(String token);
    void clear();
}
