package job_board.job_board;

import org.springframework.boot.SpringApplication;

public class TestJobBoardApplication {

	public static void main(String[] args) {
		SpringApplication.from(JobBoardApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
