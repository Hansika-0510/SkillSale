package com.skillsale.service;

import com.skillsale.dto.community.CommunityCommentDTO;
import com.skillsale.entity.CommunityComment;
import com.skillsale.entity.CommunityPost;
import com.skillsale.entity.User;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.CommunityCommentRepository;
import com.skillsale.repository.CommunityPostRepository;
import com.skillsale.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommunityCommentService {

    private final CommunityCommentRepository commentRepository;
    private final CommunityPostRepository postRepository;
    private final UserRepository userRepository;

    public CommunityCommentService(
            CommunityCommentRepository commentRepository,
            CommunityPostRepository postRepository,
            UserRepository userRepository) {

        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CommunityCommentDTO createComment(
            Long postId,
            Long userId,
            CommunityCommentDTO request) {

        if (request == null) {
            throw new InvalidDataException(
                    "Comment data cannot be null.");
        }

        CommunityPost post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Community post not found with id: " + postId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        CommunityComment comment = new CommunityComment(
                post,
                user,
                request.getContent()
        );

        return mapToDTO(commentRepository.save(comment));
    }

    public List<CommunityCommentDTO> getCommentsByPost(Long postId) {

        if (!postRepository.existsById(postId)) {
            throw new ResourceNotFoundException(
                    "Community post not found with id: " + postId);
        }

        return commentRepository
                .findByPostIdOrderByCreatedAtAsc(postId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public CommunityCommentDTO getCommentById(Long id) {

        CommunityComment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Comment not found with id: " + id));

        return mapToDTO(comment);
    }

    @Transactional
    public CommunityCommentDTO updateComment(
            Long id,
            CommunityCommentDTO request) {

        if (request == null) {
            throw new InvalidDataException(
                    "Comment data cannot be null.");
        }

        CommunityComment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Comment not found with id: " + id));

        comment.setContent(request.getContent());

        return mapToDTO(commentRepository.save(comment));
    }

    @Transactional
    public void deleteComment(Long id) {

        if (!commentRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Comment not found with id: " + id);
        }

        commentRepository.deleteById(id);
    }

    private CommunityCommentDTO mapToDTO(
            CommunityComment comment) {

        return new CommunityCommentDTO(
                comment.getId(),
                comment.getPost() != null
                        ? comment.getPost().getId()
                        : null,
                comment.getUser() != null
                        ? comment.getUser().getId()
                        : null,
                comment.getContent(),
                comment.getCreatedAt()
        );
    }
}