package com.example.demo.Repository;

import com.example.demo.Entity.Facilitator;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FacilitatorRepository extends JpaRepository<Facilitator, Long> {

    Optional<Facilitator> findByUsernameAndPassword(String username, String password);

}