package smarthire_app;

import smarthire_app.jobapplication.ApplicationStatus;
import smarthire_app.jobapplication.JobApplication;
import smarthire_app.jobapplication.JobApplicationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SmarthireAppApplicationTests {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Test
    void shouldSaveAndFindJobApplication() {
        JobApplication job = new JobApplication();
        job.setCompanyName("TestCompany");
        job.setJobTitle("Java Developer");
        job.setStatus(ApplicationStatus.APPLIED);
        job.setDateApplied(new Date());

        JobApplication saved = jobApplicationRepository.save(job);

        assertNotNull(saved.getId());
        assertEquals("TestCompany", saved.getCompanyName());
    }

    @Test
    void shouldDeleteJobApplication() {
        JobApplication job = new JobApplication();
        job.setCompanyName("DeleteMe");
        job.setJobTitle("Tester");
        job.setStatus(ApplicationStatus.REJECTED);
        job.setDateApplied(new Date());

        JobApplication saved = jobApplicationRepository.save(job);
        jobApplicationRepository.deleteById(saved.getId());

        assertFalse(jobApplicationRepository.existsById(saved.getId()));
    }
}