package job_board.job_board.job.infrastructure.persistence;



import job_board.job_board.core.infrastructure.web.viewmodel.PageResponse;
import job_board.job_board.job.application.ports.ApplicationRepository;
import job_board.job_board.job.domain.Application;
import job_board.job_board.job.infrastructure.web.dto.ApplicationFilters;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class InMemoryApplicationRepository implements ApplicationRepository {

    private final Map<String, Application> store = new HashMap<>();

    @Override
    public void save(Application app) {
        store.put(app.getId(), app);
    }


    @Override
    public Optional<Application> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Application> findByCandidateEmailAndJobId(String candidateEmail, String jobId) {
        return store.values().stream()
                .filter(a -> a.getCandidateEmail().equals(candidateEmail) && a.getJobId().equals(jobId))
                .findFirst();
    }


    @Override
    public PageResponse<Application> findAll(ApplicationFilters filters, int page, int size) {
        List<Application> filtered = store.values().stream()
                .filter(app -> {
                    if (filters == null) return true;

                    boolean matches = true;

                    if (filters.candidateName() != null)
                        matches = matches && app.getCandidateName().equals(filters.candidateName());

                    if (filters.candidateEmail() != null)
                        matches = matches && app.getCandidateEmail().equalsIgnoreCase(filters.candidateEmail());

                    if (filters.status() != null)
                        matches = matches && app.getStatus().equals(filters.status());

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
    public PageResponse<Application> findAllByJobId(String jobId, ApplicationFilters filters, int page, int size) {
        List<Application> filtered = store.values().stream()
                .filter(app -> app.getJobId().equals(jobId))
                .filter(app -> {
                    if (filters == null) return true;
                    boolean matches = true;
                    if (filters.candidateName() != null)
                        matches = matches && app.getCandidateName().equals(filters.candidateName());
                    if (filters.candidateEmail() != null)
                        matches = matches && app.getCandidateEmail().equalsIgnoreCase(filters.candidateEmail());
                    if (filters.status() != null)
                        matches = matches && app.getStatus().equals(filters.status());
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