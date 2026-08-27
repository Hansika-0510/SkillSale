package com.skillsale.repository;

import com.skillsale.entity.CommunityComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommunityCommentRepository
        extends JpaRepository<CommunityComment, Long> {

    List<CommunityComment> findByPostIdOrderByCreatedAtAsc(Long postId);

    List<CommunityComment> findByUserIdOrderByCreatedAtDesc(Long userId);
}