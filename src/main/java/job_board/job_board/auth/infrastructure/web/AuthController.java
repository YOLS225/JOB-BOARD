package job_board.job_board.auth.infrastructure.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import job_board.job_board.auth.application.usecases.Login;
import job_board.job_board.auth.application.usecases.Logout;
import job_board.job_board.auth.application.usecases.RefreshAccessToken;
import job_board.job_board.auth.application.usecases.Register;
import job_board.job_board.auth.infrastructure.web.dto.LoginDTO;
import job_board.job_board.auth.infrastructure.web.dto.RefreshTokenDTO;
import job_board.job_board.auth.infrastructure.web.viewmodel.LoginResponse;
import job_board.job_board.core.infrastructure.web.viewmodel.IdResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@Tag(name = "Authentication")
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final Register register;
    private final Login login;
    private final RefreshAccessToken refreshAccessToken;
    private final Logout logout;

    @PostMapping("/register")
    @Operation(summary = "User registration")
    @ResponseStatus(HttpStatus.CREATED)
    public IdResponse register(@Valid @RequestBody LoginDTO dto) {
        return register.execute(dto.email(), dto.password());
    }

    @PostMapping("/login")
    @Operation(summary = "User login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponse login(@Valid @RequestBody LoginDTO dto) {
        return login.execute(dto.email(), dto.password());
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh access token")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponse refresh(@Valid @RequestBody RefreshTokenDTO dto) {
        return refreshAccessToken.execute(dto.refreshToken());
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(@Valid @RequestBody RefreshTokenDTO dto) {
        logout.execute(dto.refreshToken());
    }
}
