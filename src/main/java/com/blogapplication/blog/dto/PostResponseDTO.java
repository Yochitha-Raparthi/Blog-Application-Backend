package com.blogapplication.blog.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostResponseDTO {
	private Long postId;
	private String content;
	private String title;
	private UserResponseDTO author;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private List<String>tags=new ArrayList<>();
}
