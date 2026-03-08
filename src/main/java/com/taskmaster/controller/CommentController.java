package com.taskmaster.controller;

import com.taskmaster.dto.ApiResponse;
import com.taskmaster.dto.CommentRequest;
import com.taskmaster.model.Comment;
import com.taskmaster.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks/{taskId}/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // POST /api/tasks/{taskId}/comments - add a comment to a task
    @PostMapping
    public ResponseEntity<ApiResponse> addComment(@PathVariable Long taskId,
                                                   @RequestBody CommentRequest request) {
        try {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            Comment comment = commentService.addComment(taskId, request, email);
            return ResponseEntity.ok(new ApiResponse(true, "Comment added!", comment));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/tasks/{taskId}/comments - get all comments for a task
    @GetMapping
    public ResponseEntity<ApiResponse> getComments(@PathVariable Long taskId) {
        List<Comment> comments = commentService.getCommentsForTask(taskId);
        return ResponseEntity.ok(new ApiResponse(true, "Comments fetched", comments));
    }
}
