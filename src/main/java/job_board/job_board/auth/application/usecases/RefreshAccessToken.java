package job_board.job_board.auth.application.usecases;

import job_board.job_board.auth.application.ports.RefreshTokenRepository;
import job_board.job_board.auth.application.services.JwtService;
import job_board.job_board.auth.infrastructure.web.viewmodel.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class RefreshAccessToken {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    public LoginResponse execute(String refreshToken) {
        var token = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token invalide"));

        if (token.getExpiresAt().before(new Date())) {
            refreshTokenRepository.deleteByToken(refreshToken);
            throw new RuntimeException("Refresh token expiré");
        }

        String newAccessToken = jwtService.generateToken(token.getEmail());

        return new LoginResponse(newAccessToken, refreshToken, "Token rafraîchi avec succès !");
    }
}
