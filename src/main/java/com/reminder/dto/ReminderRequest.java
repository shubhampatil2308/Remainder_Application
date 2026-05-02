package com.reminder.dto;

import com.reminder.model.Reminder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ReminderRequest {
    @NotBlank
    private String title;
    
    private String description;
    
    @NotNull
    private LocalDateTime dateTime;
    
    @NotNull
    private Reminder.Priority priority;
    
    @NotNull
    private Reminder.Frequency frequency;
}
