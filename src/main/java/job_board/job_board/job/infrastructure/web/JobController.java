package job_board.job_board.job.infrastructure.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import job_board.job_board.core.domain.model.ApplicationStatus;
import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.usecases.*;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.*;
import job_board.job_board.job.infrastructure.web.viewmodel.JobResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@Tag(name = "Job")
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {

    private final CreateJob createJob;
    private final GetJobById getJobById;
    private final GetJobs getJobs;
    private final CloseJob closeJob;
    private final ApplyAJob applyAJob;
    private final GetApplicationById getApplicationById;
    private final GetCandidacies getCandidacies;
    private final GetApplicationsByJobId getApplicationsByJobId;
    private final DecidateAnApplication decidateAnApplication;

    @PostMapping()
    @Operation(summary = "Job registration")
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse register(@Valid @RequestBody JobDTO dto) {
        return createJob.execute(
                dto.title(),
                dto.company(),
                dto.location(),
                dto.salary(),
                dto.contractType(),
                dto.status()
                );
    }


    @GetMapping("/{id}")
    @Operation(summary = "get Job information")
    @ResponseStatus(HttpStatus.OK)
    public Job getJobById(@Valid @PathVariable String id){
        return getJobById.execute(id);
    }


    @GetMapping("applications/{id}")
    @Operation(summary = "get Application information")
    @ResponseStatus(HttpStatus.OK)
    public Application getApplicationById(@Valid @PathVariable String id){
        return getApplicationById.execute(id);
    }


    @GetMapping()
    @Operation(summary = "get all Jobs information")
    @ResponseStatus(HttpStatus.OK)
    public PageResponse<Job> getJobs(
            @Valid JobFilters filters,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
            ){
        return getJobs.execute(filters,page,size);
    }

    @PatchMapping("/{id}/close")
    @Operation(summary = "close Job")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void closeJob(@Valid @PathVariable String id){
        closeJob.execute(id);
    }



    @GetMapping("/{jobId}/applications")
    @Operation(summary = "get applications for a job")
    @ResponseStatus(HttpStatus.OK)
    public PageResponse<Application> getApplicationsByJobId(
            @PathVariable String jobId,
            @Valid ApplicationFilters filters,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return getApplicationsByJobId.execute(jobId, filters, page, size);
    }

    @PostMapping("/{jobId}/applications")
    @Operation(summary = "Job application")
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse apllying(@Valid @PathVariable String jobId,@Valid @RequestBody ApplicationDTO dto) {
        return applyAJob.execute(jobId, dto.candidateName(), dto.candidateEmail());
    }


    @GetMapping("/applications")
    @Operation(summary = "get all Candidacies information")
    @ResponseStatus(HttpStatus.OK)
    public PageResponse<Application> getCandidacies(
            @Valid ApplicationFilters filters,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return getCandidacies.execute(filters,page,size);
    }


    @PatchMapping("/applications/{id}")
    @Operation(summary = "Decidate an application ")
    @ResponseStatus(HttpStatus.OK)
    public JobResponse decidateAnApplication(@Valid @PathVariable String id, @RequestBody DecidateApplicationDTO dto){
        return decidateAnApplication.execute(id,dto.status());
    }

}
