package job_board.job_board.auth.application.usecases;

import job_board.job_board.auth.application.ports.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Logout {

    private final RefreshTokenRepository refreshTokenRepository;

    public void execute(String refreshToken) {
        refreshTokenRepository.deleteByToken(refreshToken);
    }
}
