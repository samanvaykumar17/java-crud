
package com.samanvay.crud.service;

import com.samanvay.crud.model.Task;
import com.samanvay.crud.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // View all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // View task by id
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    // Update task
    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = taskRepository.findById(id)
                .orElse(null);

        if (existingTask == null) {
            return null;
        }

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(existingTask);
    }

    // Delete task
    public boolean deleteTask(Long id) {

        if (!taskRepository.existsById(id)) {
            return false;
        } 

        taskRepository.deleteById(id);
        return true;
    }
}
