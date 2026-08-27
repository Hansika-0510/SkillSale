package com.skillsale.controller;

import com.skillsale.dto.community.CommunityPostDTO;
import com.skillsale.service.CommunityPostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/community/posts")
public class CommunityPostController {

    private final CommunityPostService postService;

    public CommunityPostController(CommunityPostService postService) {
        this.postService = postService;
    }

    @PostMapping("/users/{userId}")
    public ResponseEntity<CommunityPostDTO> createPost(
            @PathVariable Long userId,
            @Valid @RequestBody CommunityPostDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(postService.createPost(userId, request));
    }

    @GetMapping
    public ResponseEntity<List<CommunityPostDTO>> getAllPosts() {

        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommunityPostDTO> getPostById(
            @PathVariable Long id) {

        return ResponseEntity.ok(postService.getPostById(id));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<CommunityPostDTO>> getPostsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(postService.getPostsByUser(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommunityPostDTO> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody CommunityPostDTO request) {

        return ResponseEntity.ok(
                postService.updatePost(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long id) {

        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}