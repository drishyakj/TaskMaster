package com.taskmaster.repository;

import com.taskmaster.model.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {

    // Get all attachments for a specific task
    List<Attachment> findByTaskId(Long taskId);
}
