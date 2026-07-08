package com.example.taskguard.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "project_initiative")
public class ProjectInitiativeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Project code cannot be empty")
    @Size(min = 3, max = 20, message = "Project code should contain 3 to 20 characters")
    @Column(unique = true)
    private String projectcode;

    @NotBlank(message = "Title cannot be empty")
    @Size(min = 3, max = 100, message = "Title should contain 3 to 100 characters")
    private String title;

    @NotBlank(message = "Description cannot be empty")
    @Size(min = 10, max = 500, message = "Description should contain 10 to 500 characters")
    private String description;

    @NotNull(message = "Budget allocated is required")
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal budgetallocated;

    @NotNull(message = "Budget consumed is required")
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal budgetconsumed;

    @NotNull(message = "Start date is required")
    private LocalDate startdate;

    @NotNull(message = "Target end date is required")
    @FutureOrPresent(message = "Target end date must be today or a future date")
    private LocalDate targetenddate;

    @ManyToOne
    @JoinColumn(name = "director_id")
    @NotNull(message = "Director is required")
    private SystemAccountEntity director;

    @NotBlank(message = "Status cannot be empty")
    private String status;

    private LocalDateTime createdat;

    private LocalDateTime updatedat;

    public ProjectInitiativeEntity(BigDecimal budgetallocated, BigDecimal budgetconsumed, LocalDateTime createdat, String description, SystemAccountEntity director, Long id, String projectcode, LocalDate startdate, String status, LocalDate targetenddate, String title, LocalDateTime updatedat) {
        this.budgetallocated = budgetallocated;
        this.budgetconsumed = budgetconsumed;
        this.createdat = createdat;
        this.description = description;
        this.director = director;
        this.id = id;
        this.projectcode = projectcode;
        this.startdate = startdate;
        this.status = status;
        this.targetenddate = targetenddate;
        this.title = title;
        this.updatedat = updatedat;
    }

    public ProjectInitiativeEntity() {
    }

    @PrePersist
    public void onCreate() {
        createdat = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedat = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectcode() {
        return projectcode;
    }

    public void setProjectcode(String projectcode) {
        this.projectcode = projectcode;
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

    public BigDecimal getBudgetallocated() {
        return budgetallocated;
    }

    public void setBudgetallocated(BigDecimal budgetallocated) {
        this.budgetallocated = budgetallocated;
    }

    public BigDecimal getBudgetconsumed() {
        return budgetconsumed;
    }

    public void setBudgetconsumed(BigDecimal budgetconsumed) {
        this.budgetconsumed = budgetconsumed;
    }

    public LocalDate getStartdate() {
        return startdate;
    }

    public void setStartdate(LocalDate startdate) {
        this.startdate = startdate;
    }

    public LocalDate getTargetenddate() {
        return targetenddate;
    }

    public void setTargetenddate(LocalDate targetenddate) {
        this.targetenddate = targetenddate;
    }

    public SystemAccountEntity getDirector() {
        return director;
    }

    public void setDirector(SystemAccountEntity director) {
        this.director = director;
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