package com.example.taskguard.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "system_account")
public class SystemAccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotBlank(message = "Gmail is required")
    @Email(message = "Enter a valid Gmail")
    private String gmail;

    @NotBlank(message = "Password is required")
    private String passwordhash;

    @Column(name = "full_name")
    @NotBlank(message = "Full name is required")
    private String fullname;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Role is required")
    private Role domainrole;

    @NotNull(message = "Active status is required")
    private Boolean isactive;

    private LocalDateTime createdat;

    public SystemAccountEntity() {
    }

    public SystemAccountEntity(Long id, String gmail, String passwordhash,
            String fullname, Role domainrole,
            Boolean isactive, LocalDateTime createdat) {
        this.id = id;
        this.gmail = gmail;
        this.passwordhash = passwordhash;
        this.fullname = fullname;
        this.domainrole = domainrole;
        this.isactive = isactive;
        this.createdat = createdat;
    }

    @PrePersist
    public void onCreate() {
        this.createdat = LocalDateTime.now();
    }

    public enum Role {
        ADMIN,
        MANAGER,
        EMPLOYEE
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public String getPasswordhash() {
        return passwordhash;
    }

    public void setPasswordhash(String passwordhash) {
        this.passwordhash = passwordhash;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public Role getDomainrole() {
        return domainrole;
    }

    public void setDomainrole(Role domainrole) {
        this.domainrole = domainrole;
    }

    public Boolean getIsactive() {
        return isactive;
    }

    public void setIsactive(Boolean isactive) {
        this.isactive = isactive;
    }

    public LocalDateTime getCreatedat() {
        return createdat;
    }

    public void setCreatedat(LocalDateTime createdat) {
        this.createdat = createdat;
    }
}