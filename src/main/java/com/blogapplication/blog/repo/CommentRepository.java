package com.blogapplication.blog.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapplication.blog.model.Comment;

public interface CommentRepository extends JpaRepository<Comment,Long>{
	List<Comment> findByPost_PostId(Long postId);
}
