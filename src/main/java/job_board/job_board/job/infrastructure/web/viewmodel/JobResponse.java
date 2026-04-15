package job_board.job_board.job.infrastructure.web.viewmodel;

public record JobResponse(
        String id,
        Boolean success,
        String message

) {}
