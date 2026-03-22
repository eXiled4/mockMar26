package org.example.mockback.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PATCH /api/v1/tasks/{id}/completed
 */
@SuppressWarnings("unused")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompletedUpdateRequest {

    @NotNull(message = "completed must be provided")
    private Boolean completed;
}
