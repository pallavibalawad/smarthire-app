package smarthire_app.jobapplication;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class JobApplicationService {
  private final JobApplicationRepository repository;

  public JobApplication create(JobApplication jobApplication){
    return repository.save(jobApplication);
  }

  public List<JobApplication> findAll(){
    return repository.findAll();
  }

  public JobApplication findById(long id){
    return repository.findById(id)
            .orElseThrow(()-> new IllegalArgumentException("not found " +id));
  }

  public JobApplication update(Long id, JobApplication incoming) {
    JobApplication existing = findById(id);
    existing.setCompanyName(incoming.getCompanyName());
    existing.setJobTitle(incoming.getJobTitle());
    existing.setStatus(incoming.getStatus());
    existing.setDateApplied(incoming.getDateApplied());
    existing.setNotes(incoming.getNotes());
    return repository.save(existing);
  }


  public void delete(Long id) {
    if (!repository.existsById(id)) {
      throw new IllegalArgumentException("JobApplication not found: " + id);
    }
    repository.deleteById(id);
  }


  public List<JobApplication> findByStatus(String status) {
    ApplicationStatus appStatus = ApplicationStatus.valueOf(status.toUpperCase());
    return repository.findByStatus(appStatus);
  }

  public List<JobApplication> findByCompanyName(String companyName){
    return repository.findByCompanyName(companyName);
  }

}
