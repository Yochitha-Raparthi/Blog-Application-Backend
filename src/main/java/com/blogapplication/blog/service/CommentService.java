package com.blogapplication.blog.service;

import java.util.List;

import com.blogapplication.blog.dto.CommentRequestDTO;
import com.blogapplication.blog.dto.CommentResponseDTO;

public interface CommentService {

    CommentResponseDTO addComment(Long postId, CommentRequestDTO dto);

    List<CommentResponseDTO> getCommentsByPostId(Long postId);

    CommentResponseDTO updateComment(
    	    Long postId, Long commentId, CommentRequestDTO dto);

    	void deleteComment(Long postId, Long commentId);
}