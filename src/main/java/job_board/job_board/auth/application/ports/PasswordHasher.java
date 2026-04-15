package job_board.job_board.auth.application.ports;

public interface PasswordHasher {
    String hash(String plainPassword);
    boolean match(String plainPassword, String hashedPassword);
}