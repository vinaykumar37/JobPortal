package com.jobportal.entity;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.persistence.*;
@Entity @Table(name="jobs")
public class Job {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(length=2000) private String description;
 private String skills; private String location; private BigDecimal salary; private String companyName;
 private LocalDate postedDate=LocalDate.now();
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="posted_by") private User postedBy;
 public Job() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getSkills(){return skills;} public void setSkills(String v){skills=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public BigDecimal getSalary(){return salary;} public void setSalary(BigDecimal v){salary=v;}
 public String getCompanyName(){return companyName;} public void setCompanyName(String v){companyName=v;}
 public LocalDate getPostedDate(){return postedDate;} public void setPostedDate(LocalDate v){postedDate=v;}
 public User getPostedBy(){return postedBy;} public void setPostedBy(User v){postedBy=v;}
}
