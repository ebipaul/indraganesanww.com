package com.example.demo.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String registerNumber;

    private LocalDate dateOfBirth;

    private String studentCode;
    private String degree;
    private String academicYear;
    private String institution;
    private String email;
    private String address;

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRegisterNumber() {
        return registerNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public String getDegree() {
        return degree;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public String getInstitution() {
        return institution;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRegisterNumber(String registerNumber) {
        this.registerNumber = registerNumber;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}