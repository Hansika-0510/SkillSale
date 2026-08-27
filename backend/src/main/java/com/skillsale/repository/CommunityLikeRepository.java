package com.skillsale.repository;

import com.skillsale.entity.CommunityLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CommunityLikeRepository
        extends JpaRepository<CommunityLike, Long> {

    Optional<CommunityLike> findByPostIdAndUserId(
            Long postId, Long userId);

    List<CommunityLike> findByPostId(Long postId);

    long countByPostId(Long postId);

    boolean existsByPostIdAndUserId(Long postId, Long userId);
}