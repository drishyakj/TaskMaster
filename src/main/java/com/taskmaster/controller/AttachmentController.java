package com.taskmaster.controller;

import com.taskmaster.dto.ApiResponse;
import com.taskmaster.model.Attachment;
import com.taskmaster.service.AttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks/{taskId}/attachments")
public class AttachmentController {

    @Autowired
    private AttachmentService attachmentService;

    // POST /api/tasks/{taskId}/attachments - upload a file
    @PostMapping
    public ResponseEntity<ApiResponse> upload(@PathVariable Long taskId,
                                               @RequestParam("file") MultipartFile file) {
        try {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            Attachment attachment = attachmentService.uploadAttachment(taskId, file, email);

            // Return basic info, not the raw bytes
            Map<String, Object> info = new HashMap<>();
            info.put("id", attachment.getId());
            info.put("fileName", attachment.getFileName());
            info.put("fileType", attachment.getFileType());

            return ResponseEntity.ok(new ApiResponse(true, "File uploaded!", info));
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(new ApiResponse(false, "Upload failed: " + e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/tasks/{taskId}/attachments - list attachments for a task
    @GetMapping
    public ResponseEntity<ApiResponse> listAttachments(@PathVariable Long taskId) {
        List<Attachment> attachments = attachmentService.getAttachmentsForTask(taskId);

        // Only return metadata, not the file bytes
        List<Map<String, Object>> result = new ArrayList<>();
        for (Attachment a : attachments) {
            Map<String, Object> info = new HashMap<>();
            info.put("id", a.getId());
            info.put("fileName", a.getFileName());
            info.put("fileType", a.getFileType());
            result.add(info);
        }

        return ResponseEntity.ok(new ApiResponse(true, "Attachments fetched", result));
    }

    // GET /api/tasks/{taskId}/attachments/{attachmentId}/download - download a file
    @GetMapping("/{attachmentId}/download")
    public ResponseEntity<byte[]> downloadAttachment(@PathVariable Long taskId,
                                                      @PathVariable Long attachmentId) {
        Attachment attachment = attachmentService.getAttachmentById(attachmentId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + attachment.getFileName() + "\"")
                .contentType(MediaType.parseMediaType(attachment.getFileType()))
                .body(attachment.getFileData());
    }
}
