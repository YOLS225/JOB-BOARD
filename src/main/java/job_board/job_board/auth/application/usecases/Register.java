package job_board.job_board.auth.application.usecases;

import job_board.job_board.auth.application.ports.PasswordHasher;
import job_board.job_board.auth.application.ports.UserRepository;
import job_board.job_board.auth.domain.User;
import job_board.job_board.core.domain.exceptions.ConflictException;
import job_board.job_board.core.infrastructure.web.viewmodel.IdResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Register {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public IdResponse execute(String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new ConflictException("Email déjà utilisé");
        }

        var user = new User(
                UUID.randomUUID().toString(),
                email,
                passwordHasher.hash(password)
        );

        userRepository.save(user);
        return new IdResponse(user.getId());
    }
}