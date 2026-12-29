package com.blogapplication.blog.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.blogapplication.blog.dto.PostRequestDTO;
import com.blogapplication.blog.dto.PostResponseDTO;
import com.blogapplication.blog.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {
	private final PostService postService;
	public PostController(PostService postService) {
		this.postService=postService;
	}
	
	@PostMapping("/create")
	PostResponseDTO createPost(@RequestBody PostRequestDTO post) {
		return postService.createPost(post);
	}
	
	@GetMapping("/getAll")
	Page<PostResponseDTO> getAllPosts(Pageable page){
		return postService.getAllPosts(page);
	}
	
	@GetMapping("getById/{postId}")
	PostResponseDTO getPostById(@PathVariable Long postId) {
		return postService.getPostById(postId);
	}
	
	@PutMapping("/update/{postId}")
	PostResponseDTO updatePost(@PathVariable Long postId, @RequestBody PostRequestDTO p) {
		return postService.updatePost(postId, p);
	}
	
	@DeleteMapping("/delete/{postId}")
    String deletePost(@PathVariable Long postId) {
    	 postService.deletePost(postId);
    	   return postId+" post deleted";
    }
	
	@GetMapping("/search")
    List<PostResponseDTO> searchPostsByTitle(@RequestParam String title) {
    	   return postService.searchPostsByTitle(title);
    }
	
	 @GetMapping("/my-posts")
	    public List<PostResponseDTO> getMyPosts() {
	        return postService.getMyPosts();
	    }
}
