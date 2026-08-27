package com.skillsale.repository;

import com.skillsale.entity.CommunityPost;
import com.skillsale.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommunityPostRepository extends JpaRepository<CommunityPost, Long> {

    List<CommunityPost> findAllByOrderByCreatedAtDesc();

    List<CommunityPost> findByUserOrderByCreatedAtDesc(User user);
}