package com.reminder.scheduler;

import com.reminder.model.Reminder;
import com.reminder.repository.ReminderRepository;
import com.reminder.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class NotificationScheduler {

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @org.springframework.transaction.annotation.Transactional
    @Scheduled(fixedRate = 60000) // Check every minute
    public void checkReminders() {
        System.out.println("[Scheduler] Checking for due reminders at: " + LocalDateTime.now());
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime windowEnd = now.plusMinutes(1);

        List<Reminder> dueReminders = reminderRepository.findByDateTimeBetweenAndCompleted(now.minusMinutes(1), windowEnd, false);
        System.out.println("[Scheduler] Found " + dueReminders.size() + " reminders to process.");

        for (Reminder reminder : dueReminders) {
            System.out.println("[Scheduler] Processing '" + reminder.getTitle() + "' - Notified: " + reminder.isNotified());
            if (!reminder.isNotified()) {
                // Send Email
                emailService.sendEmail(
                        reminder.getUser().getEmail(),
                        "Reminder: " + reminder.getTitle(),
                        "Hi " + reminder.getUser().getName() + ",\n\nYour reminder '" + reminder.getTitle() + "' is due now!\n\nDescription: " + reminder.getDescription()
                );

                // Send WebSocket notification for Browser Alert
                messagingTemplate.convertAndSend(
                    "/topic/alerts/" + reminder.getUser().getEmail(), 
                    reminder
                );
                System.out.println("[Scheduler] Sent WebSocket alert to: " + reminder.getUser().getEmail());

                if (reminder.getFrequency() == Reminder.Frequency.ONCE) {
                    reminder.setNotified(true);
                } else {
                    // Reschedule for next occurrence
                    if (reminder.getFrequency() == Reminder.Frequency.DAILY) {
                        reminder.setDateTime(reminder.getDateTime().plusDays(1));
                    } else if (reminder.getFrequency() == Reminder.Frequency.WEEKLY) {
                        reminder.setDateTime(reminder.getDateTime().plusWeeks(1));
                    }
                    // Keep notified false for the next occurrence
                    reminder.setNotified(false);
                }
                
                reminderRepository.save(reminder);
                System.out.println("[Scheduler] Reminder updated and saved: " + reminder.getTitle());
            }
        }
    }
}
