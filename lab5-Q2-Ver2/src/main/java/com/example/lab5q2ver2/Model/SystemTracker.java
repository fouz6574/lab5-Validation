package com.example.lab5q2ver2.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SystemTracker {

    @NotNull(message = "ID can't be null")
    @Size(min = 3, message = "ID length must be more than 2")
    private String id;

    @NotNull(message = "Title can'ot be null")
    @Size(min = 9, message = "Title length must be more than 8")
    private String title;

    @NotNull(message = "Description can't be null")
    @Size(min = 16, message = "Description length must be more than 15")
    private String description;

    @NotNull(message = "Status can't be null")
    @Pattern(regexp = "^(Not Started|In Progress|Completed)$",
            message = "Status must be Not Started, In Progress, or Completed only")
    private String status;

    @NotNull(message = "Company name can't be null")
    @Size(min = 7, message = "Company name length must be more than 6")
    private String companyName;
}
