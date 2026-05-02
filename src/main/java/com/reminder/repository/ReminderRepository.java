package com.reminder.repository;

import com.reminder.model.Reminder;
import com.reminder.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByUser(User user);
    List<Reminder> findByUserAndCompleted(User user, boolean completed);
    List<Reminder> findByDateTimeBetweenAndCompleted(LocalDateTime start, LocalDateTime end, boolean completed);
}
