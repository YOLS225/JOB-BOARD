package job_board.job_board.job.infrastructure.persistence;

import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.JobFilters;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Optional;
import jakarta.persistence.criteria.Predicate;

@Repository
@Primary
public class SQLJobRepository implements JobRepository {

    private final JobJpaRepository jpa;

    public SQLJobRepository(JobJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(Job job) {
        jpa.save(job);
    }


    @Override
    public Optional<Job> findById(String id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Job> findByTitleAndCompany(String title, String company) {
        return jpa.findByTitleAndCompany(title, company);
    }

    @Override
    public PageResponse<Job> findAll(JobFilters filters, int page, int size) {
        Specification<Job> spec = (root, query, cb) -> {
            var predicates = new ArrayList<Predicate>();
            if (filters != null) {
                if (filters.contractType() != null)
                    predicates.add(cb.equal(root.get("contractType"), filters.contractType()));
                if (filters.location() != null)
                    predicates.add(cb.equal(cb.lower(root.get("location")), filters.location().toLowerCase()));
                if (filters.minSalary() != null)
                    predicates.add(cb.greaterThanOrEqualTo(root.get("salary"), filters.minSalary()));
                if (filters.status() != null)
                    predicates.add(cb.equal(root.get("status"), filters.status()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        var result = jpa.findAll(spec, PageRequest.of(page, size));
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
