package com.blogapplication.blog.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapplication.blog.model.Post;

public interface PostRepository extends JpaRepository<Post,Long>{
	List<Post> findByTitleContainingIgnoreCase(String title);

    List<Post> findByAuthor_UserId(Long userId);
}
