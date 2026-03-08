package com.taskmaster.repository;

import com.taskmaster.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Get comments for a specific task, ordered by creation time
    List<Comment> findByTaskIdOrderByCreatedAtAsc(Long taskId);
}
