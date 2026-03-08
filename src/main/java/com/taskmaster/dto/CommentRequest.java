package com.taskmaster.dto;

// Used when adding a comment to a task
public class CommentRequest {

    private String content;

    public CommentRequest() {}

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
