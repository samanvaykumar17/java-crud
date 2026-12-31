
package com.samanvay.crud.service;

import com.samanvay.crud.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final ConcurrentHashMap<Long, Task> tasks =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    // Create task
    public Task createTask(Task task) {
        Long id = idGenerator.getAndIncrement();

        task.setId(id);
        tasks.put(id, task);

        return task;
    }

    // View all tasks
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    // Update task
    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = tasks.get(id);

        if (existingTask == null) {
            return null;
        }

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());

        return existingTask;
    }

    // Delete task
    public boolean deleteTask(Long id) {
        return tasks.remove(id) != null;
    }
}
