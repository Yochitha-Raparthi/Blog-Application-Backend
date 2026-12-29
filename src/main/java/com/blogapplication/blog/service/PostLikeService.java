package com.blogapplication.blog.service;

public interface PostLikeService {

    void likePost(Long postId);

    void unlikePost(Long postId);

    boolean hasUserLikedPost(Long postId);

    long getLikeCount(Long postId);
}