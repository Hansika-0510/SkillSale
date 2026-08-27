package com.skillsale.service;

import com.skillsale.dto.community.CommunityLikeDTO;
import com.skillsale.entity.CommunityLike;
import com.skillsale.entity.CommunityPost;
import com.skillsale.entity.User;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.CommunityLikeRepository;
import com.skillsale.repository.CommunityPostRepository;
import com.skillsale.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommunityLikeService {

    private final CommunityLikeRepository likeRepository;
    private final CommunityPostRepository postRepository;
    private final UserRepository userRepository;

    public CommunityLikeService(
            CommunityLikeRepository likeRepository,
            CommunityPostRepository postRepository,
            UserRepository userRepository) {

        this.likeRepository = likeRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CommunityLikeDTO likePost(Long postId, Long userId) {

        CommunityPost post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Community post not found with id: " + postId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        if (likeRepository.existsByPostIdAndUserId(postId, userId)) {
            throw new InvalidDataException(
                    "User has already liked this post.");
        }

        CommunityLike like = new CommunityLike(post, user);

        return mapToDTO(likeRepository.save(like));
    }

    @Transactional
    public void unlikePost(Long postId, Long userId) {

        CommunityLike like = likeRepository
                .findByPostIdAndUserId(postId, userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Like not found for this user and post."));

        likeRepository.delete(like);
    }

    public List<CommunityLikeDTO> getLikesByPost(Long postId) {

        if (!postRepository.existsById(postId)) {
            throw new ResourceNotFoundException(
                    "Community post not found with id: " + postId);
        }

        return likeRepository.findByPostId(postId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public long getLikeCount(Long postId) {

        if (!postRepository.existsById(postId)) {
            throw new ResourceNotFoundException(
                    "Community post not found with id: " + postId);
        }

        return likeRepository.countByPostId(postId);
    }

    private CommunityLikeDTO mapToDTO(CommunityLike like) {

        return new CommunityLikeDTO(
                like.getId(),
                like.getPost() != null
                        ? like.getPost().getId()
                        : null,
                like.getUser() != null
                        ? like.getUser().getId()
                        : null,
                like.getCreatedAt()
        );
    }
}