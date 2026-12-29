package com.blogapplication.blog.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapplication.blog.model.PostLike;

public interface PostLikeRepository extends JpaRepository<PostLike,Long>{
	 boolean existsByUser_UserIdAndPost_PostId(Long userId, Long postId);

	    long countByPost_PostId(Long postId);

	    void deleteByUser_UserIdAndPost_PostId(Long userId, Long postId);
}
