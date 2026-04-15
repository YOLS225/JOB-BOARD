package job_board.job_board.auth.application.usecases;

import job_board.job_board.auth.application.ports.PasswordHasher;
import job_board.job_board.auth.application.ports.RefreshTokenRepository;
import job_board.job_board.auth.application.ports.UserRepository;
import job_board.job_board.auth.application.services.JwtService;
import job_board.job_board.auth.domain.RefreshToken;
import job_board.job_board.auth.infrastructure.web.viewmodel.LoginResponse;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Login {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordHasher passwordHasher;
    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${REFRESH_TOKEN_EXPIRATION}")
    private long refreshTokenExpiration;

    public LoginResponse execute(String email, String password) {
        var recoveredUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Adresse email incorrecte"));

        if (!passwordHasher.match(password, recoveredUser.getPasswordHash())) {
            throw new RuntimeException("Mot de passe incorrecte");
        }

        String accessToken = jwtService.generateToken(recoveredUser.getEmail());

        String refreshTokenValue = UUID.randomUUID().toString();
        refreshTokenRepository.save(RefreshToken.builder()
                .token(refreshTokenValue)
                .email(recoveredUser.getEmail())
                .expiresAt(new Date(System.currentTimeMillis() + refreshTokenExpiration))
                .build());

        return new LoginResponse(accessToken, refreshTokenValue, "Connexion réussie avec succès !");
    }
}
