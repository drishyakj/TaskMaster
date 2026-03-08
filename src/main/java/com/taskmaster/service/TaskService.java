package com.taskmaster.service;

import com.taskmaster.dto.TaskRequest;
import com.taskmaster.model.Task;
import com.taskmaster.model.Team;
import com.taskmaster.model.User;
import com.taskmaster.repository.TaskRepository;
import com.taskmaster.repository.TeamRepository;
import com.taskmaster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TeamRepository teamRepository;

    // Create a new task
    public Task createTask(TaskRequest request, String creatorEmail) {
        User creator = userRepository.findByEmail(creatorEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setStatus(request.getStatus() != null ? request.getStatus() : "OPEN");
        task.setPriority(request.getPriority() != null ? request.getPriority() : "MEDIUM");
        task.setCreator(creator);
        task.setCreatedAt(LocalDateTime.now());

        // Set assignee if provided
        if (request.getAssigneeId() != null) {
            User assignee = userRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
            task.setAssignee(assignee);
        }

        // Set team if provided
        if (request.getTeamId() != null) {
            Team team = teamRepository.findById(request.getTeamId())
                    .orElseThrow(() -> new RuntimeException("Team not found"));
            task.setTeam(team);
        }

        return taskRepository.save(task);
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get task by ID
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    // Get tasks assigned to the logged-in user
    public List<Task> getMyTasks(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return taskRepository.findByAssignee(user);
    }

    // Update an existing task
    public Task updateTask(Long id, TaskRequest request) {
        Task task = getTaskById(id);

        if (request.getTitle() != null) task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getDueDate() != null) task.setDueDate(request.getDueDate());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        if (request.getPriority() != null) task.setPriority(request.getPriority());

        if (request.getAssigneeId() != null) {
            User assignee = userRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));
            task.setAssignee(assignee);
        }

        return taskRepository.save(task);
    }

    // Delete a task
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
    }

    // Filter tasks by status
    public List<Task> filterByStatus(String status) {
        return taskRepository.findByStatus(status);
    }

    // Search tasks by keyword in title or description
    public List<Task> searchTasks(String keyword) {
        List<Task> byTitle = taskRepository.findByTitleContainingIgnoreCase(keyword);
        List<Task> byDesc = taskRepository.findByDescriptionContainingIgnoreCase(keyword);

        // Combine results and remove duplicates
        List<Task> combined = new ArrayList<>(byTitle);
        for (Task t : byDesc) {
            if (!combined.contains(t)) {
                combined.add(t);
            }
        }
        return combined;
    }
}
