package com.jobportal.entity;
import java.time.LocalDateTime;
import jakarta.persistence.*;
@Entity @Table(name="applications", uniqueConstraints=@UniqueConstraint(columnNames={"job_id","candidate_id"}))
public class JobApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="job_id") private Job job;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="candidate_id") private User candidate;
 @Enumerated(EnumType.STRING) private ApplicationStatus status=ApplicationStatus.APPLIED;
 private LocalDateTime appliedAt=LocalDateTime.now();
 public JobApplication() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Job getJob(){return job;} public void setJob(Job v){job=v;}
 public User getCandidate(){return candidate;} public void setCandidate(User v){candidate=v;}
 public ApplicationStatus getStatus(){return status;} public void setStatus(ApplicationStatus v){status=v;}
 public LocalDateTime getAppliedAt(){return appliedAt;} public void setAppliedAt(LocalDateTime v){appliedAt=v;}
}
