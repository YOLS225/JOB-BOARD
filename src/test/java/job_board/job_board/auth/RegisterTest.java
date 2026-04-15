package job_board.job_board.auth;

import job_board.job_board.auth.application.ports.PasswordHasher;
import job_board.job_board.auth.application.ports.UserRepository;
import job_board.job_board.auth.application.usecases.Register;
import job_board.job_board.auth.infrastructure.persistence.InMemoryUserRepository;
import job_board.job_board.core.domain.exceptions.ConflictException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class RegisterTest {

    private final UserRepository userRepository = new InMemoryUserRepository();
    private final PasswordHasher passwordHasher = new FakePasswordHasher();
    private final Register useCase = new Register(userRepository, passwordHasher);

    @BeforeEach
    void setUp() {
        userRepository.clear();
    }

    @Test
    void shouldRegisterAUser() {
        var response = useCase.execute("yoann@fan.ci", "yoann1234");

        assertThat(response.id()).isNotNull();
        assertThat(userRepository.findById(response.id())).isPresent();
        assertThat(userRepository.findByEmail("yoann@fan.ci")).isPresent();
    }

    @Test
    void shouldHashThePassword() {
        var response = useCase.execute("yoann@fan.ci", "yoann1234");

        var user = userRepository.findById(response.id()).get();
        assertThat(user.getPasswordHash()).isNotEqualTo("yoann1234");
    }

    @Test
    void shouldThrowWhenEmailAlreadyUsed() {
        useCase.execute("yoann@fan.ci", "yoann1234");

        assertThatThrownBy(() -> useCase.execute("yoann@fan.ci", "autrepass"))
                .isInstanceOf(ConflictException.class);
    }

    // Fake simple pour les tests unitaires — pas de BCrypt, ultra rapide
    static class FakePasswordHasher implements PasswordHasher {
        @Override
        public String hash(String plainPassword) {
            return "hashed:" + plainPassword;
        }

        @Override
        public boolean match(String plainPassword, String hashedPassword) {
            return hashedPassword.equals("hashed:" + plainPassword);
        }
    }
}