package smarthire_app.jobapplication;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/job-applications")
public class JobApplicationController {
    private final JobApplicationService service;

    @PostMapping
    public ResponseEntity<JobApplication> create(@RequestBody JobApplication jobApplication){
        JobApplication saved = service.create(jobApplication);
        return ResponseEntity.created(URI.create("/api/job-applications/" + saved.getId())).body(saved);
    }

    @GetMapping
    public List<JobApplication> list() {
      return service.findAll();
    }

    @GetMapping("/{id}")
    public JobApplication listOfOne(@PathVariable long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public JobApplication update(@PathVariable long id, @RequestBody JobApplication jobApplication){
        return service.update(id, jobApplication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }



    }








