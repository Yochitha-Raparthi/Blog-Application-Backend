
package com.blogapplication.blog.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.blogapplication.blog.dto.CommentRequestDTO;
import com.blogapplication.blog.dto.CommentResponseDTO;
import com.blogapplication.blog.service.CommentService;

@RestController
@RequestMapping("/api/posts/{postId}/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public CommentResponseDTO addComment(
            @PathVariable Long postId,
            @RequestBody CommentRequestDTO dto) {
        return commentService.addComment(postId, dto);
    }

    @GetMapping
    public List<CommentResponseDTO> getComments(
            @PathVariable Long postId) {
        return commentService.getCommentsByPostId(postId);
    }

    @PutMapping("/{commentId}")
    public CommentResponseDTO updateComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestBody CommentRequestDTO dto) {
        return commentService.updateComment(postId, commentId, dto);
    }

    @DeleteMapping("/{commentId}")
    public String deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId) {

        commentService.deleteComment(postId, commentId);

        return "Comment deleted successfully";
    }
}
