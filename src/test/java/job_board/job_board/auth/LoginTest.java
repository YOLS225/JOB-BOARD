package job_board.job_board.auth;

import job_board.job_board.auth.application.ports.PasswordHasher;
import job_board.job_board.auth.application.ports.RefreshTokenRepository;
import job_board.job_board.auth.application.ports.UserRepository;
import job_board.job_board.auth.application.services.JwtService;
import job_board.job_board.auth.application.usecases.Login;
import job_board.job_board.auth.domain.User;
import job_board.job_board.auth.infrastructure.persistence.InMemoryRefreshTokenRepository;
import job_board.job_board.auth.infrastructure.persistence.InMemoryUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


class LoginTest {
    private final UserRepository userRepository = new InMemoryUserRepository();
    private final PasswordHasher passwordHasher = new RegisterTest.FakePasswordHasher();
    private final JwtService jwtService = new FakeJwtService();
    private final RefreshTokenRepository refreshTokenRepository = new InMemoryRefreshTokenRepository();
    private final Login useCase = new Login(userRepository, jwtService, passwordHasher, refreshTokenRepository);

    User existingUser = User.builder()
            .id(UUID.randomUUID().toString())
            .email("yoann@fan.ci")
            .passwordHash(passwordHasher.hash("yoann1234"))
            .build();

    @BeforeEach
    void setUp() {
        userRepository.clear();
        userRepository.save(existingUser);
    }

    @Test
    void shouldLoggedInUser() {
        var response = useCase.execute("yoann@fan.ci", "yoann1234");

        assertThat(response.token()).isNotNull();
        assertThat(response.token()).isEqualTo("fake-token-yoann@fan.ci");
    }

    @Test
    void shouldThrowEmailIsIncorrect() {
        assertThatThrownBy(() -> useCase.execute("yoann12@fan.ci", "yoann1234"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Adresse email incorrecte");
    }

    @Test
    void shouldThrowPasswordIsIncorrect() {
        assertThatThrownBy(() -> useCase.execute("yoann@fan.ci", "mauvaismdp"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Mot de passe incorrecte");
    }

    static class FakeJwtService implements JwtService {
        @Override
        public String generateToken(String email) {
            return "fake-token-" + email;
        }

        @Override
        public User extractUserFromToken(String token) {
            String email = token.replace("fake-token-", "");
            return new User(null, email, null);
        }

        @Override
        public String generateTokenWithClaims(String username, java.util.Map<String, Object> extraClaims) {
            return "fake-token-" + username;
        }

        @Override
        public boolean validateToken(String token, String username) {
            return token.equals("fake-token-" + username);
        }

        @Override
        public String extractUsername(String token) {
            return token.replace("fake-token-", "");
        }
    }
}
