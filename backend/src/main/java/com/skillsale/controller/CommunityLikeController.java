package com.skillsale.controller;

import com.skillsale.dto.community.CommunityLikeDTO;
import com.skillsale.service.CommunityLikeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/community")
public class CommunityLikeController {

    private final CommunityLikeService likeService;

    public CommunityLikeController(
            CommunityLikeService likeService) {

        this.likeService = likeService;
    }

    @PostMapping("/posts/{postId}/users/{userId}/like")
    public ResponseEntity<CommunityLikeDTO> likePost(
            @PathVariable Long postId,
            @PathVariable Long userId) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(likeService.likePost(postId, userId));
    }

    @DeleteMapping("/posts/{postId}/users/{userId}/like")
    public ResponseEntity<Void> unlikePost(
            @PathVariable Long postId,
            @PathVariable Long userId) {

        likeService.unlikePost(postId, userId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/posts/{postId}/likes")
    public ResponseEntity<List<CommunityLikeDTO>> getLikesByPost(
            @PathVariable Long postId) {

        return ResponseEntity.ok(
                likeService.getLikesByPost(postId));
    }

    @GetMapping("/posts/{postId}/likes/count")
    public ResponseEntity<Long> getLikeCount(
            @PathVariable Long postId) {

        return ResponseEntity.ok(
                likeService.getLikeCount(postId));
    }
}