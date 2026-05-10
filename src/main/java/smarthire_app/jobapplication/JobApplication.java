package smarthire_app.jobapplication;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import smarthire_app.user.User;

import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "job_applications")
public class JobApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    @NotBlank(message = "Company name is required")
    private String companyName;


    @Column(nullable = false)
    @NotBlank(message = "Jobtitle is Required")
    private String jobTitle;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length =32)
    private ApplicationStatus status;

    @NotNull(message = "Date applied is required")
    @Column(nullable = false)
    private Date dateApplied;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
