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
@Table(name = "project_milestone")
public class ProjectMilestoneEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "initiative_id")
    @NotNull(message = "Initiative is required")
    private ProjectInitiativeEntity initiative;

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Target date is required")
    private LocalDate targetdate;

    @NotNull(message = "Allocated hours is required")
    @Positive(message = "Allocated hours must be greater than 0")
    private Integer allocatedhours;

    @NotBlank(message = "Status is required")
    private String status;

    private LocalDateTime createdat;

    public ProjectMilestoneEntity(Long id, ProjectInitiativeEntity initiative, String title, LocalDate targetdate,
            Integer allocatedhours, String status, LocalDateTime createdat) {
        this.id = id;
        this.initiative = initiative;
        this.title = title;
        this.targetdate = targetdate;
        this.allocatedhours = allocatedhours;
        this.status = status;
        this.createdat = createdat;
    }

    public ProjectMilestoneEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProjectInitiativeEntity getInitiative() {
        return initiative;
    }

    public void setInitiative(ProjectInitiativeEntity initiative) {
        this.initiative = initiative;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getTargetdate() {
        return targetdate;
    }

    public void setTargetdate(LocalDate targetdate) {
        this.targetdate = targetdate;
    }

    public Integer getAllocatedhours() {
        return allocatedhours;
    }

    public void setAllocatedhours(Integer allocatedhours) {
        this.allocatedhours = allocatedhours;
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
}