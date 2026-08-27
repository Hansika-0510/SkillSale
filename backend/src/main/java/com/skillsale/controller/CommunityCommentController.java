package com.skillsale.controller;

import com.skillsale.dto.community.CommunityCommentDTO;
import com.skillsale.service.CommunityCommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/community")
public class CommunityCommentController {

    private final CommunityCommentService commentService;

    public CommunityCommentController(
            CommunityCommentService commentService) {

        this.commentService = commentService;
    }

    @PostMapping("/posts/{postId}/users/{userId}/comments")
    public ResponseEntity<CommunityCommentDTO> createComment(
            @PathVariable Long postId,
            @PathVariable Long userId,
            @Valid @RequestBody CommunityCommentDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(commentService.createComment(
                        postId, userId, request));
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommunityCommentDTO>> getCommentsByPost(
            @PathVariable Long postId) {

        return ResponseEntity.ok(
                commentService.getCommentsByPost(postId));
    }

    @GetMapping("/comments/{id}")
    public ResponseEntity<CommunityCommentDTO> getCommentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                commentService.getCommentById(id));
    }

    @PutMapping("/comments/{id}")
    public ResponseEntity<CommunityCommentDTO> updateComment(
            @PathVariable Long id,
            @Valid @RequestBody CommunityCommentDTO request) {

        return ResponseEntity.ok(
                commentService.updateComment(id, request));
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long id) {

        commentService.deleteComment(id);

        return ResponseEntity.noContent().build();
    }
}