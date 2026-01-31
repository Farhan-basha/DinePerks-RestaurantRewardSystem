package com.dineperks.controller;

import com.dineperks.model.ContactMessage;
import com.dineperks.repository.ContactMessageRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:5173")
public class ContactController {

    private final ContactMessageRepository repository;

    public ContactController(ContactMessageRepository repository) {
        this.repository = repository;
    }

    @PostMapping(
            consumes = "application/json",
            produces = "application/json"
    )
    public ResponseEntity<?> submitMessage(@Valid @RequestBody ContactMessage message) {
        repository.save(message);
        return ResponseEntity.ok(
                Map.of("message", "Message received successfully")
        );
    }
}
