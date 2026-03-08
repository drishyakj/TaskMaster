package com.taskmaster.dto;

import java.time.LocalDate;

// Used for creating and updating tasks
public class TaskRequest {

    private String title;
    private String description;
    private LocalDate dueDate;
    private String status;    // OPEN, IN_PROGRESS, COMPLETED
    private String priority;  // LOW, MEDIUM, HIGH
    private Long assigneeId;
    private Long teamId;

    public TaskRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }
}
