package com.reminder.service;

import com.reminder.dto.ReminderRequest;
import com.reminder.model.Reminder;
import com.reminder.model.User;
import com.reminder.repository.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReminderService {
    @Autowired
    private ReminderRepository reminderRepository;

    public List<Reminder> getRemindersByUser(User user) {
        return reminderRepository.findByUser(user);
    }

    public List<Reminder> getPendingRemindersByUser(User user) {
        return reminderRepository.findByUserAndCompleted(user, false);
    }

    @Transactional
    public Reminder createReminder(ReminderRequest request, User user) {
        Reminder reminder = new Reminder();
        reminder.setTitle(request.getTitle());
        reminder.setDescription(request.getDescription());
        reminder.setDateTime(request.getDateTime());
        reminder.setPriority(request.getPriority());
        reminder.setFrequency(request.getFrequency());
        reminder.setUser(user);
        return reminderRepository.save(reminder);
    }

    @Transactional
    public Reminder updateReminder(Long id, ReminderRequest request, User user) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));
        
        if (!reminder.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        reminder.setTitle(request.getTitle());
        reminder.setDescription(request.getDescription());
        reminder.setDateTime(request.getDateTime());
        reminder.setPriority(request.getPriority());
        reminder.setFrequency(request.getFrequency());
        reminder.setNotified(false); // Reset notification flag so user gets notified again for updated time
        
        return reminderRepository.save(reminder);
    }

    @Transactional
    public Reminder toggleComplete(Long id, User user) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        if (!reminder.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        reminder.setCompleted(!reminder.isCompleted());
        return reminderRepository.save(reminder);
    }

    @Transactional
    public void deleteReminder(Long id, User user) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        if (!reminder.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        reminderRepository.delete(reminder);
    }
}
