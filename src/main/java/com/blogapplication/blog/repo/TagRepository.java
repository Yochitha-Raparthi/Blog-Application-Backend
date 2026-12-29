package com.blogapplication.blog.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapplication.blog.model.Tag;

public interface TagRepository extends JpaRepository<Tag,Long>{
	Optional<Tag> findByName(String name);
}
