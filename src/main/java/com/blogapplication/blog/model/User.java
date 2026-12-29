package com.blogapplication.blog.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long userId;
	@Column(nullable=false, length=100)
	private String name;
	@Column(nullable=false, unique=true, length=254)
	private String email;
	@Column(nullable = false)
	private String password;
	private LocalDateTime createdAt;
	
	@PrePersist
	protected void onCreate() {
	    createdAt = LocalDateTime.now();
	}
	
	@OneToMany(mappedBy = "author")
	private List<Post> posts = new ArrayList<>();

	@OneToMany(mappedBy = "user")
	private List<Comment> comments = new ArrayList<>();

	@OneToMany(mappedBy = "user")
	private List<PostLike> likes = new ArrayList<>();
}
