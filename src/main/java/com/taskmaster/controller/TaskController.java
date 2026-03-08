package com.taskmaster.controller;

import com.taskmaster.dto.ApiResponse;
import com.taskmaster.dto.TaskRequest;
import com.taskmaster.model.Task;
import com.taskmaster.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // POST /api/tasks - create a new task
    @PostMapping
    public ResponseEntity<ApiResponse> createTask(@RequestBody TaskRequest request) {
        try {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            Task task = taskService.createTask(request, email);
            return ResponseEntity.ok(new ApiResponse(true, "Task created!", task));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/tasks - get all tasks (optionally filter or search)
    @GetMapping
    public ResponseEntity<ApiResponse> getAllTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search) {

        List<Task> tasks;

        if (status != null && !status.isEmpty()) {
            tasks = taskService.filterByStatus(status);
        } else if (search != null && !search.isEmpty()) {
            tasks = taskService.searchTasks(search);
        } else {
            tasks = taskService.getAllTasks();
        }

        return ResponseEntity.ok(new ApiResponse(true, "Tasks fetched", tasks));
    }

    // GET /api/tasks/my - get tasks assigned to the current user
    @GetMapping("/my")
    public ResponseEntity<ApiResponse> getMyTasks() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        List<Task> tasks = taskService.getMyTasks(email);
        return ResponseEntity.ok(new ApiResponse(true, "My tasks fetched", tasks));
    }

    // GET /api/tasks/{id} - get a task by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getTask(@PathVariable Long id) {
        try {
            Task task = taskService.getTaskById(id);
            return ResponseEntity.ok(new ApiResponse(true, "Task found", task));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // PUT /api/tasks/{id} - update a task
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        try {
            Task task = taskService.updateTask(id, request);
            return ResponseEntity.ok(new ApiResponse(true, "Task updated!", task));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // DELETE /api/tasks/{id} - delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteTask(@PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return ResponseEntity.ok(new ApiResponse(true, "Task deleted!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}
