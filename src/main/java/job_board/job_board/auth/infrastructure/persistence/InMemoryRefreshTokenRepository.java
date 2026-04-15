package job_board.job_board.auth.infrastructure.persistence;

import job_board.job_board.auth.application.ports.RefreshTokenRepository;
import job_board.job_board.auth.domain.RefreshToken;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryRefreshTokenRepository implements RefreshTokenRepository {

    private final Map<String, RefreshToken> store = new HashMap<>();

    @Override
    public void save(RefreshToken token) {
        store.put(token.getToken(), token);
    }

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return Optional.ofNullable(store.get(token));
    }

    @Override
    public void deleteByToken(String token) {
        store.remove(token);
    }

    @Override
    public void clear() {
        store.clear();
    }
}
