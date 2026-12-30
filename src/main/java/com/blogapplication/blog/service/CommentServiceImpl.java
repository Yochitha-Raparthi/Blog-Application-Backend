
package com.blogapplication.blog.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.blogapplication.blog.dto.CommentRequestDTO;
import com.blogapplication.blog.dto.CommentResponseDTO;
import com.blogapplication.blog.dto.UserResponseDTO;
import com.blogapplication.blog.exception.UserNotFoundException;
import com.blogapplication.blog.model.Comment;
import com.blogapplication.blog.model.Post;
import com.blogapplication.blog.model.User;
import com.blogapplication.blog.repo.CommentRepository;
import com.blogapplication.blog.repo.PostRepository;
import com.blogapplication.blog.repo.UserRepository;

@Service
@Transactional
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepo;
    private final PostRepository postRepo;
    private final UserRepository userRepo;

    public CommentServiceImpl(CommentRepository commentRepo,
                              PostRepository postRepo,
                              UserRepository userRepo) {
        this.commentRepo = commentRepo;
        this.postRepo = postRepo;
        this.userRepo = userRepo;
    }

    private User getLoggedInUser() {
        Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()
                || "anonymousUser".equals(auth.getPrincipal())) {
        	throw new ResponseStatusException(
        		    HttpStatus.UNAUTHORIZED,
        		    "User is not authenticated"
        		);
        }

        return userRepo.findByEmail(auth.getName())
            .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    private Comment getComment(Long commentId) {
        return commentRepo.findById(commentId)
            .orElseThrow(() -> new IllegalArgumentException("Comment not found"));
    }

    private CommentResponseDTO convertToDTO(Comment comment) {
        User user = comment.getUser();

        UserResponseDTO userDTO = new UserResponseDTO(
            user.getUserId(),
            user.getName(),
            user.getEmail()
        );

        return new CommentResponseDTO(
            comment.getCommentId(),
            comment.getContent(),
            userDTO,
            comment.getCreatedAt()
        );
    }

    @Override
    public CommentResponseDTO addComment(Long postId, CommentRequestDTO dto) {
        User user = getLoggedInUser();

        Post post = postRepo.findById(postId)
            .orElseThrow(() -> new IllegalArgumentException("Post not found"));

        Comment comment = new Comment();
        comment.setContent(dto.getContent());
        comment.setUser(user);
        comment.setPost(post);

        return convertToDTO(commentRepo.save(comment));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentResponseDTO> getCommentsByPostId(Long postId) {
        if (!postRepo.existsById(postId)) {
            throw new IllegalArgumentException("Post not found");
        }

        return commentRepo.findByPost_PostId(postId)
            .stream()
            .map(this::convertToDTO)
            .toList();
    }

    @Override
    public CommentResponseDTO updateComment(
            Long postId, Long commentId, CommentRequestDTO dto) {

        User user = getLoggedInUser();
        Comment comment = getComment(commentId);

        // Verify that the comment belongs to the requested post
        if (!comment.getPost().getPostId().equals(postId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Comment not found in this post");
        }

        // Verify comment ownership
        if (!comment.getUser().getUserId().equals(user.getUserId())) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "You cannot update this comment");
        }

        comment.setContent(dto.getContent());

        return convertToDTO(commentRepo.save(comment));
    }

    @Override
    public void deleteComment(Long postId, Long commentId) {

        User user = getLoggedInUser();
        Comment comment = getComment(commentId);

        if (!comment.getPost().getPostId().equals(postId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Comment not found in this post");
        }

        if (!comment.getUser().getUserId().equals(user.getUserId())) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "You cannot delete this comment");
        }

        commentRepo.delete(comment);
    }
}
