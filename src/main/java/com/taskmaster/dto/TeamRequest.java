package com.taskmaster.dto;

// Used for creating a new team
public class TeamRequest {

    private String name;
    private String description;

    public TeamRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
