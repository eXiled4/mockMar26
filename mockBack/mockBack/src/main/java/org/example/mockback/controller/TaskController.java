package org.example.mockback.controller;

import org.example.mockback.model.Task;
import org.example.mockback.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.example.mockback.dto.CompletedUpdateRequest;
import java.net.URI;
import java.util.List;

/**
 * REST controller for Task resources.
 */
@RestController
@RequestMapping("/api/v1/tasks")
@Validated
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> all() {
        return taskService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        return taskService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody Task task) {
        Task created = taskService.create(task);
        // Return 201 Created with Location header
        return ResponseEntity.created(URI.create("/api/v1/tasks/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @Valid @RequestBody Task task) {
        return taskService.update(id, task)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = taskService.delete(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    // Patch endpoint to update only the 'completed' flag of a Task
    @PatchMapping("/{id}/completed")
    public ResponseEntity<Task> updateCompletedById(@PathVariable Long id,
                                                    @Valid @RequestBody CompletedUpdateRequest request) {
        return taskService.updateCompleted(id, request.getCompleted())
                .map(task -> ResponseEntity.ok(task))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Also accept PATCH directly at /api/v1/tasks/{id} for a minimal partial update payload
    // that only contains the completed flag (e.g. { "completed": true }).
    @PatchMapping("/{id}")
    public ResponseEntity<Task> patchCompleted(@PathVariable Long id,
                                               @Valid @RequestBody CompletedUpdateRequest request) {
        return taskService.updateCompleted(id, request.getCompleted())
                .map(task -> ResponseEntity.ok(task))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}


