package com.skillsale.service;

import com.skillsale.dto.community.CommunityPostDTO;
import com.skillsale.entity.CommunityPost;
import com.skillsale.entity.User;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.CommunityPostRepository;
import com.skillsale.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommunityPostService {

    private final CommunityPostRepository postRepository;
    private final UserRepository userRepository;

    public CommunityPostService(CommunityPostRepository postRepository,
                                UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CommunityPostDTO createPost(Long userId, CommunityPostDTO request) {

        if (request == null) {
            throw new InvalidDataException("Post data cannot be null.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        CommunityPost post = new CommunityPost(
                user,
                request.getTitle(),
                request.getContent()
        );

        return mapToDTO(postRepository.save(post));
    }

    public List<CommunityPostDTO> getAllPosts() {

        return postRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public CommunityPostDTO getPostById(Long id) {

        CommunityPost post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Community post not found with id: " + id));

        return mapToDTO(post);
    }

    public List<CommunityPostDTO> getPostsByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        return postRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Transactional
    public CommunityPostDTO updatePost(Long id, CommunityPostDTO request) {

        if (request == null) {
            throw new InvalidDataException("Post data cannot be null.");
        }

        CommunityPost post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Community post not found with id: " + id));

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());

        return mapToDTO(postRepository.save(post));
    }

    @Transactional
    public void deletePost(Long id) {

        if (!postRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Community post not found with id: " + id);
        }

        postRepository.deleteById(id);
    }

    private CommunityPostDTO mapToDTO(CommunityPost post) {

        return new CommunityPostDTO(
                post.getId(),
                post.getUser() != null ? post.getUser().getId() : null,
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}