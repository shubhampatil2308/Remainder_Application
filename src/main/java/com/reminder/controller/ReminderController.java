package com.reminder.controller;

import com.reminder.dto.ReminderRequest;
import com.reminder.model.Reminder;
import com.reminder.model.User;
import com.reminder.repository.UserRepository;
import com.reminder.service.ReminderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/reminders")
public class ReminderController {
    @Autowired
    private ReminderService reminderService;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findByEmail(userDetails.getUsername()).orElseThrow();
    }

    @GetMapping
    public List<Reminder> getAllReminders() {
        return reminderService.getRemindersByUser(getCurrentUser());
    }

    @PostMapping
    public Reminder createReminder(@Valid @RequestBody ReminderRequest request) {
        return reminderService.createReminder(request, getCurrentUser());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateReminder(@PathVariable Long id, @Valid @RequestBody ReminderRequest request) {
        try {
            return ResponseEntity.ok(reminderService.updateReminder(id, request, getCurrentUser()));
        } catch (Exception e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<?> toggleComplete(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(reminderService.toggleComplete(id, getCurrentUser()));
        } catch (Exception e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReminder(@PathVariable Long id) {
        try {
            reminderService.deleteReminder(id, getCurrentUser());
            return ResponseEntity.ok("Reminder deleted");
        } catch (Exception e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }
}
