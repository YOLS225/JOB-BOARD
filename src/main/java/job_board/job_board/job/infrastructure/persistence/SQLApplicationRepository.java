package job_board.job_board.job.infrastructure.persistence;

import jakarta.persistence.criteria.Predicate;
import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.domain.Application;

import job_board.job_board.job.infrastructure.web.dto.ApplicationFilters;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Optional;

@Repository
@Primary
public class SQLApplicationRepository implements ApplicationRepository {

    private final ApplicationJpaRepository jpa;

    public SQLApplicationRepository(ApplicationJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(Application application) {
        jpa.save(application);
    }


    @Override
    public Optional<Application> findById(String id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Application> findByCandidateEmailAndJobId(String candidateEmail, String jobId) {
        return jpa.findByCandidateEmailAndJobId(candidateEmail, jobId);
    }


    @Override
    public PageResponse<Application> findAll(ApplicationFilters filters, int page, int size) {
        var result = jpa.findAll(buildSpec(null, filters), PageRequest.of(page, size));
        return toPageResponse(result);
    }

    @Override
    public PageResponse<Application> findAllByJobId(String jobId, ApplicationFilters filters, int page, int size) {
        var result = jpa.findAll(buildSpec(jobId, filters), PageRequest.of(page, size));
        return toPageResponse(result);
    }

    private Specification<Application> buildSpec(String jobId, ApplicationFilters filters) {
        return (root, query, cb) -> {
            var predicates = new ArrayList<Predicate>();
            if (jobId != null)
                predicates.add(cb.equal(root.get("jobId"), jobId));
            if (filters != null) {
                if (filters.candidateName() != null)
                    predicates.add(cb.equal(root.get("candidateName"), filters.candidateName()));
                if (filters.candidateEmail() != null)
                    predicates.add(cb.equal(cb.lower(root.get("candidateEmail")), filters.candidateEmail().toLowerCase()));
                if (filters.status() != null)
                    predicates.add(cb.equal(root.get("status"), filters.status()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    private PageResponse<Application> toPageResponse(org.springframework.data.domain.Page<Application> result) {
        return new PageResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    @Override
    public void clear() {
        jpa.deleteAll();
    }
}
