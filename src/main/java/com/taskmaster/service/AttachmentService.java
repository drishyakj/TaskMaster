package com.taskmaster.service;

import com.taskmaster.model.Attachment;
import com.taskmaster.model.Task;
import com.taskmaster.model.User;
import com.taskmaster.repository.AttachmentRepository;
import com.taskmaster.repository.TaskRepository;
import com.taskmaster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class AttachmentService {

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    // Upload a file and attach it to a task
    public Attachment uploadAttachment(Long taskId, MultipartFile file, String uploaderEmail) throws IOException {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));

        User uploader = userRepository.findByEmail(uploaderEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Attachment attachment = new Attachment();
        attachment.setFileName(file.getOriginalFilename());
        attachment.setFileType(file.getContentType());
        attachment.setFileData(file.getBytes());
        attachment.setTask(task);
        attachment.setUploader(uploader);

        return attachmentRepository.save(attachment);
    }

    // Get all attachments for a task
    public List<Attachment> getAttachmentsForTask(Long taskId) {
        return attachmentRepository.findByTaskId(taskId);
    }

    // Get a single attachment by ID (for download)
    public Attachment getAttachmentById(Long id) {
        return attachmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attachment not found with id: " + id));
    }
}
