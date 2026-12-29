
package com.blogapplication.blog.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.blogapplication.blog.dto.PostRequestDTO;
import com.blogapplication.blog.dto.PostResponseDTO;
import com.blogapplication.blog.dto.UserResponseDTO;
import com.blogapplication.blog.exception.AccessDeniedException;
import com.blogapplication.blog.exception.UserNotFoundException;
import com.blogapplication.blog.model.Post;
import com.blogapplication.blog.model.Tag;
import com.blogapplication.blog.model.User;
import com.blogapplication.blog.repo.PostRepository;
import com.blogapplication.blog.repo.TagRepository;
import com.blogapplication.blog.repo.UserRepository;

@Service
@Transactional
public class PostServiceImpl implements PostService {

    private final PostRepository postRepo;
    private final UserRepository userRepo;
    private final TagRepository tagRepo;

    public PostServiceImpl(PostRepository postRepo,
                           UserRepository userRepo,
                           TagRepository tagRepo) {
        this.postRepo = postRepo;
        this.userRepo = userRepo;
        this.tagRepo = tagRepo;
    }

    private User getLoggedInUser() {
        Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()
                || "anonymousUser".equals(auth.getPrincipal())) {
            throw new IllegalStateException("User is not authenticated");
        }

        return userRepo.findByEmail(auth.getName())
            .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    private Post getPost(Long postId) {
        return postRepo.findById(postId)
            .orElseThrow(() -> new IllegalArgumentException("Post not found"));
    }

    private void checkOwnership(Post post, User user) {
        if (!post.getAuthor().getUserId().equals(user.getUserId())) {
            throw new AccessDeniedException("You cannot modify this post");
        }
    }

    private Set<Tag> getTags(List<String> tagNames) {
        Set<Tag> tags = new HashSet<>();

        if (tagNames == null) {
            return tags;
        }

        for (String name : tagNames) {
            if (name == null || name.isBlank()) {
                continue;
            }

            String normalizedName = name.trim();

            Tag tag = tagRepo.findByName(normalizedName)
                .orElseGet(() -> {
                    Tag newTag = new Tag();
                    newTag.setName(normalizedName);
                    return tagRepo.save(newTag);
                });

            tags.add(tag);
        }

        return tags;
    }

    private PostResponseDTO convertToDTO(Post post) {
        UserResponseDTO author = new UserResponseDTO(
            post.getAuthor().getUserId(),
            post.getAuthor().getName(),
            post.getAuthor().getEmail()
        );

        List<String> tags = post.getTags().stream()
            .map(Tag::getName)
            .toList();

        return new PostResponseDTO(
            post.getPostId(),
            post.getContent(),
            post.getTitle(),
            author,
            post.getCreatedAt(),
            post.getUpdatedAt(),
            new ArrayList<>(tags)
        );
    }

    @Override
    public PostResponseDTO createPost(PostRequestDTO p) {
        User user = getLoggedInUser();

        Post post = new Post();
        post.setTitle(p.getTitle());
        post.setContent(p.getContent());
        post.setAuthor(user);
        post.setTags(getTags(p.getTags()));

        return convertToDTO(postRepo.save(post));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostResponseDTO> getAllPosts(Pageable pageable) {
        return postRepo.findAll(pageable).map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public PostResponseDTO getPostById(Long postId) {
        return convertToDTO(getPost(postId));
    }

    @Override
    public PostResponseDTO updatePost(Long postId, PostRequestDTO p) {
        User user = getLoggedInUser();
        Post post = getPost(postId);

        checkOwnership(post, user);

        post.setTitle(p.getTitle());
        post.setContent(p.getContent());
        post.setTags(getTags(p.getTags()));

        return convertToDTO(postRepo.save(post));
    }

    @Override
    public void deletePost(Long postId) {
        User user = getLoggedInUser();
        Post post = getPost(postId);

        checkOwnership(post, user);
        postRepo.delete(post);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponseDTO> searchPostsByTitle(String title) {
        return postRepo.findByTitleContainingIgnoreCase(title)
            .stream()
            .map(this::convertToDTO)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponseDTO> getMyPosts() {

        User user = getLoggedInUser();

        return postRepo.findByAuthor_UserId(user.getUserId())
            .stream()
            .map(this::convertToDTO)
            .toList();
    }
}
