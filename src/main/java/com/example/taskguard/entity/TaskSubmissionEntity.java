package com.example.taskguard.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "project_submission")
public class TaskSubmissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "task_id")
    @NotNull(message = "Task is required")
    private ProjectTaskEntity task;

    @ManyToOne
    @JoinColumn(name = "contributor_id")
    @NotNull(message = "Contributor is required")
    private SystemAccountEntity contributor;

    @NotNull(message = "Hours spent is required")
    @Positive(message = "Hours spent must be greater than 0")
    private Integer hoursspent;

    @NotBlank(message = "Submission notes are required")
    private String submissionnotes;

    @NotBlank(message = "Reviewer feedback is required")
    private String reviewerfeedback;

    @NotBlank(message = "Completion status is required")
    private String completionstatus;

    private LocalDateTime submittedat;

    public TaskSubmissionEntity(Long id, ProjectTaskEntity task,
            SystemAccountEntity contributor, Integer hoursspent,
            String submissionnotes, String reviewerfeedback,
            String completionstatus, LocalDateTime submittedat) {
        this.id = id;
        this.task = task;
        this.contributor = contributor;
        this.hoursspent = hoursspent;
        this.submissionnotes = submissionnotes;
        this.reviewerfeedback = reviewerfeedback;
        this.completionstatus = completionstatus;
        this.submittedat = submittedat;
    }

    public TaskSubmissionEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProjectTaskEntity getTask() {
        return task;
    }

    public void setTask(ProjectTaskEntity task) {
        this.task = task;
    }

    public SystemAccountEntity getContributor() {
        return contributor;
    }

    public void setContributor(SystemAccountEntity contributor) {
        this.contributor = contributor;
    }

    public Integer getHoursspent() {
        return hoursspent;
    }

    public void setHoursspent(Integer hoursspent) {
        this.hoursspent = hoursspent;
    }

    public String getSubmissionnotes() {
        return submissionnotes;
    }

    public void setSubmissionnotes(String submissionnotes) {
        this.submissionnotes = submissionnotes;
    }

    public String getReviewerfeedback() {
        return reviewerfeedback;
    }

    public void setReviewerfeedback(String reviewerfeedback) {
        this.reviewerfeedback = reviewerfeedback;
    }

    public String getCompletionstatus() {
        return completionstatus;
    }

    public void setCompletionstatus(String completionstatus) {
        this.completionstatus = completionstatus;
    }

    public LocalDateTime getSubmittedat() {
        return submittedat;
    }

    public void setSubmittedat(LocalDateTime submittedat) {
        this.submittedat = submittedat;
    }
}