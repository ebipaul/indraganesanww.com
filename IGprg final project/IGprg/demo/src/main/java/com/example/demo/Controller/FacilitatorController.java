package com.example.demo.Controller;

import com.example.demo.Entity.Facilitator;
import com.example.demo.Service.FacilitatorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/facilitators")
@CrossOrigin(origins = "*")
public class FacilitatorController {

    @Autowired
    private FacilitatorService facilitatorService;

    // ✅ Add Facilitator
    @PostMapping
    public Facilitator addFacilitator(@RequestBody Facilitator facilitator) {
        return facilitatorService.saveFacilitator(facilitator);
    }

    // ✅ Login Facilitator
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Facilitator facilitator) {

        Optional<Facilitator> user = facilitatorService.login(
                facilitator.getUsername(),
                facilitator.getPassword()
        );

        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity
                    .badRequest()
                    .body("Invalid username or password");
        }
    }

    // ✅ Get Facilitator By ID
    @GetMapping("/{id}")
    public Optional<Facilitator> getFacilitator(@PathVariable Long id) {
        return facilitatorService.getFacilitatorById(id);
    }
}