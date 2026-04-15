package job_board.job_board.job.infrastructure.persistence;



import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.JobRepository;
import job_board.job_board.job.domain.Job;
import job_board.job_board.job.infrastructure.web.dto.JobFilters;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class InMemoryJobRepository implements JobRepository {

    private final Map<String, Job> store = new HashMap<>();

    @Override
    public void save(Job job) {
        store.put(job.getId(), job);
    }


    @Override
    public Optional<Job> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Job> findByTitleAndCompany(String title, String company) {
        return store.values().stream()
                .filter(
                        u -> u.getTitle().equals(title)
                                || u.getCompany().equals(company)
                )
                .findFirst();
    }

    @Override
    public PageResponse<Job> findAll(JobFilters filters, int page, int size) {
        List<Job> filtered = store.values().stream()
                .filter(job -> {
                    if (filters == null) return true;

                    boolean matches = true;

                    if (filters.contractType() != null)
                        matches = matches && job.getContractType().equals(filters.contractType());

                    if (filters.location() != null)
                        matches = matches && job.getLocation().equalsIgnoreCase(filters.location());

                    if (filters.minSalary() != null)
                        matches = matches && job.getSalary() >= filters.minSalary();

                    if (filters.status() != null)
                        matches = matches && job.getStatus().equals(filters.status());

                    return matches;
                })
                .toList();

        int totalElements = filtered.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int fromIndex = Math.min(page * size, totalElements);
        int toIndex = Math.min(fromIndex + size, totalElements);

        return new PageResponse<>(
                filtered.subList(fromIndex, toIndex),
                page,
                size,
                totalElements,
                totalPages
        );
    }

    @Override
    public void clear() {
        store.clear();
    }
}