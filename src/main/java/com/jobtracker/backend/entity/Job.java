package com.jobtracker.backend.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="jobs")
public class Job {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String company;

    private String role;

    private String status;

    private LocalDate appliedDate;


    public Job() {
    }


    public Job(String company, String role, String status, LocalDate appliedDate) {
        this.company = company;
        this.role = role;
        this.status = status;
        this.appliedDate = appliedDate;
    }


    public Long getId() {
        return id;
    }


    public String getCompany() {
        return company;
    }


    public String getRole() {
        return role;
    }


    public String getStatus() {
        return status;
    }


    public LocalDate getAppliedDate() {
        return appliedDate;
    }


    public void setCompany(String company) {
        this.company = company;
    }


    public void setRole(String role) {
        this.role = role;
    }


    public void setStatus(String status) {
        this.status = status;
    }


    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }
}