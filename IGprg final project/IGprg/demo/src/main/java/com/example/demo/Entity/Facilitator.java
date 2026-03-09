package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "facilitators")
public class Facilitator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "password", nullable = false, length = 100)
    private String password;

    // Default Constructor
    public Facilitator() {
    }

    // Parameterized Constructor
    public Facilitator(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getter Methods
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Setter Methods
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "Facilitator{" +
                "id=" + id +
                ", username='" + username + '\'' +
                '}';
    }
}