package org.example.mockback.service;

import org.example.mockback.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Lightweight in-memory service for Task management.
 */
@Service
public class TaskService {

    private final Map<Long, Task> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Task create(Task task) {
        long id = idGenerator.incrementAndGet();
        task.setId(id);
        // Ensure default for completed if client omitted it
        if (task.getCompleted() == null) {
            task.setCompleted(false);
        }
        storage.put(id, task);
        return task;
    }

    public Optional<Task> update(Long id, Task update) {
        return Optional.ofNullable(storage.computeIfPresent(id, (k, existing) -> {
            existing.setTitle(update.getTitle());
            existing.setDescription(update.getDescription());
            // Only overwrite completed if provided in the update payload
            if (update.getCompleted() != null) {
                existing.setCompleted(update.getCompleted());
            }
            return existing;
        }));
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }

    public Optional<Task> updateCompleted(Long id, Boolean completed) {
        return Optional.ofNullable(storage.computeIfPresent(id, (k, existing) -> {
            existing.setCompleted(completed != null ? completed : false);
            return existing;
        }));
    }

    // For tests or initialization
    public void clear() {
        storage.clear();
        idGenerator.set(0);
    }
}

