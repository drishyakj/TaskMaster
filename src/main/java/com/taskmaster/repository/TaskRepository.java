package com.taskmaster.repository;

import com.taskmaster.model.Task;
import com.taskmaster.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Get all tasks assigned to a specific user
    List<Task> findByAssignee(User assignee);

    // Filter tasks by status
    List<Task> findByStatus(String status);

    // Search by title containing keyword (case-insensitive)
    List<Task> findByTitleContainingIgnoreCase(String keyword);

    // Search by description containing keyword
    List<Task> findByDescriptionContainingIgnoreCase(String keyword);

    // Get tasks by team
    List<Task> findByTeamId(Long teamId);
}
