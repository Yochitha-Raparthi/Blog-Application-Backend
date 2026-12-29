package com.blogapplication.blog.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponseDTO {

	private Long commentId;
	private String content;
	private UserResponseDTO user;
	private LocalDateTime createdAt;
	
}
