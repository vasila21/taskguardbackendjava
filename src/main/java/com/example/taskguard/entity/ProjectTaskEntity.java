package com.example.taskguard.entity;

import java.time.LocalDate;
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
@Table(name = "project_task")
public class ProjectTaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Task code is required")
    private String taskcode;

    @ManyToOne
    @JoinColumn(name = "initiative_id")
    @NotNull(message = "Initiative is required")
    private ProjectInitiativeEntity initiative;

    @ManyToOne
    @JoinColumn(name = "milestone_id")
    @NotNull(message = "Milestone is required")
    private ProjectMilestoneEntity milestone;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Priority is required")
    private String priority;

    @NotNull(message = "Estimated hours is required")
    @Positive(message = "Estimated hours must be greater than 0")
    private Integer estimatedhours;

    @NotNull(message = "Logged hours is required")
    @Positive(message = "Logged hours must be greater than 0")
    private Integer loggedhours;

    @NotNull(message = "Due date is required")
    private LocalDate duedate;

    @ManyToOne
    @JoinColumn(name = "assignee_id")
    @NotNull(message = "Assignee is required")
    private SystemAccountEntity assignee;

    @NotBlank(message = "Status is required")
    private String status;

    private LocalDateTime createdat;

    private LocalDateTime updatedat;

    public ProjectTaskEntity(Long id, String taskcode, ProjectInitiativeEntity initiative,
            ProjectMilestoneEntity milestone, String title, String description,
            String priority, Integer estimatedhours, Integer loggedhours,
            LocalDate duedate, SystemAccountEntity assignee, String status,
            LocalDateTime createdat, LocalDateTime updatedat) {
        this.id = id;
        this.taskcode = taskcode;
        this.initiative = initiative;
        this.milestone = milestone;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.estimatedhours = estimatedhours;
        this.loggedhours = loggedhours;
        this.duedate = duedate;
        this.assignee = assignee;
        this.status = status;
        this.createdat = createdat;
        this.updatedat = updatedat;
    }

    public ProjectTaskEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskcode() {
        return taskcode;
    }

    public void setTaskcode(String taskcode) {
        this.taskcode = taskcode;
    }

    public ProjectInitiativeEntity getInitiative() {
        return initiative;
    }

    public void setInitiative(ProjectInitiativeEntity initiative) {
        this.initiative = initiative;
    }

    public ProjectMilestoneEntity getMilestone() {
        return milestone;
    }

    public void setMilestone(ProjectMilestoneEntity milestone) {
        this.milestone = milestone;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public Integer getEstimatedhours() {
        return estimatedhours;
    }

    public void setEstimatedhours(Integer estimatedhours) {
        this.estimatedhours = estimatedhours;
    }

    public Integer getLoggedhours() {
        return loggedhours;
    }

    public void setLoggedhours(Integer loggedhours) {
        this.loggedhours = loggedhours;
    }

    public LocalDate getDuedate() {
        return duedate;
    }

    public void setDuedate(LocalDate duedate) {
        this.duedate = duedate;
    }

    public SystemAccountEntity getAssignee() {
        return assignee;
    }

    public void setAssignee(SystemAccountEntity assignee) {
        this.assignee = assignee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedat() {
        return createdat;
    }

    public void setCreatedat(LocalDateTime createdat) {
        this.createdat = createdat;
    }

    public LocalDateTime getUpdatedat() {
        return updatedat;
    }

    public void setUpdatedat(LocalDateTime updatedat) {
        this.updatedat = updatedat;
    }
}