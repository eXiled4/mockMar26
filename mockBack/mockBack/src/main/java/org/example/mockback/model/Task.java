package org.example.mockback.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;

/**
 * Simple Task model used by the API.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    // Unique identifier for the task
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    // Optional description
    private String description;

    // Completion flag (nullable to detect omitted fields during updates)
    @Builder.Default
    private Boolean completed = false;
}


