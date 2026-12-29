package com.blogapplication.blog.controller;

import org.springframework.web.bind.annotation.*;

import com.blogapplication.blog.service.PostLikeService;

@RestController
@RequestMapping("/api/posts/{postId}/likes")
public class PostLikeController {

    private final PostLikeService likeService;

    public PostLikeController(PostLikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping
    public String likePost(@PathVariable Long postId) {
        likeService.likePost(postId);
        return "Post liked successfully";
    }

    @DeleteMapping
    public String unlikePost(@PathVariable Long postId) {
        likeService.unlikePost(postId);
        return "Post unliked successfully";
    }

    @GetMapping("/status")
    public boolean hasUserLikedPost(@PathVariable Long postId) {
        return likeService.hasUserLikedPost(postId);
    }

    @GetMapping("/count")
    public long getLikeCount(@PathVariable Long postId) {
        return likeService.getLikeCount(postId);
    }
}
