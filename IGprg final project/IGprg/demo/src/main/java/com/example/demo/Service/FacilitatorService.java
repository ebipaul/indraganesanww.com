package com.example.demo.Service;

import com.example.demo.Entity.Facilitator;
import com.example.demo.Repository.FacilitatorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FacilitatorService {

    @Autowired
    private FacilitatorRepository facilitatorRepository;

    public Facilitator saveFacilitator(Facilitator facilitator) {
        return facilitatorRepository.save(facilitator);
    }

    public Optional<Facilitator> login(String username, String password) {
        return facilitatorRepository.findByUsernameAndPassword(username, password);
    }

    public Optional<Facilitator> getFacilitatorById(Long id) {
        return facilitatorRepository.findById(id);
    }
}