package com.blogapplication.blog.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.blogapplication.blog.dto.PostRequestDTO;
import com.blogapplication.blog.dto.PostResponseDTO;
import com.blogapplication.blog.model.User;

public interface PostService {

	PostResponseDTO createPost(PostRequestDTO p);
	Page<PostResponseDTO> getAllPosts(Pageable pageable);
	PostResponseDTO getPostById(Long postId);
	PostResponseDTO updatePost(Long postId, PostRequestDTO p);
	void deletePost(Long postId);
	List<PostResponseDTO> searchPostsByTitle(String title);
	List<PostResponseDTO> getMyPosts();
}
