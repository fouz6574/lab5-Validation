package com.example.lab5q3ver2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
        import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {

    @NotNull(message = "ID can't be null")
    @Size(min = 3, message = "ID length must be more than 2")
    private String id;

    // Description: Cannot be null, length more than 15
    @NotNull(message = "Description can't be null")
    @Size(min = 16, message = "Description length must be more than 15")
    private String description;

    // Capacity: Cannot be null, must be number > 25
    @NotNull(message = "Capacity can't be null")
    @Min(value = 26, message = "Capacity must be more than 25")
    private Integer capacity;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime startDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime endDate;
}
