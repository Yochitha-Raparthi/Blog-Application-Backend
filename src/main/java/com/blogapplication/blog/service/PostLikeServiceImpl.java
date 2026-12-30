
package com.blogapplication.blog.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.blogapplication.blog.exception.UserNotFoundException;
import com.blogapplication.blog.model.Post;
import com.blogapplication.blog.model.PostLike;
import com.blogapplication.blog.model.User;
import com.blogapplication.blog.repo.PostLikeRepository;
import com.blogapplication.blog.repo.PostRepository;
import com.blogapplication.blog.repo.UserRepository;

@Service
@Transactional
public class PostLikeServiceImpl implements PostLikeService {

    private final PostLikeRepository likeRepo;
    private final PostRepository postRepo;
    private final UserRepository userRepo;

    public PostLikeServiceImpl(
            PostLikeRepository likeRepo,
            PostRepository postRepo,
            UserRepository userRepo) {
        this.likeRepo = likeRepo;
        this.postRepo = postRepo;
        this.userRepo = userRepo;
    }

    private User getLoggedInUser() {

        Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()
                || "anonymousUser".equals(auth.getPrincipal())) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "User is not authenticated"
            );
        }

        return userRepo.findByEmail(auth.getName())
            .orElseThrow(() ->
                new UserNotFoundException("User not found"));
    }

    private Post getPost(Long postId) {

        return postRepo.findById(postId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Post not found"
                ));
    }

    @Override
    public void likePost(Long postId) {

        User user = getLoggedInUser();
        Post post = getPost(postId);

        boolean alreadyLiked =
            likeRepo.existsByUser_UserIdAndPost_PostId(
                user.getUserId(), postId);

        if (alreadyLiked) {
            return;
        }

        PostLike like = new PostLike();
        like.setUser(user);
        like.setPost(post);

        likeRepo.save(like);
    }

    @Override
    public void unlikePost(Long postId) {

        User user = getLoggedInUser();
        getPost(postId);

        likeRepo.deleteByUser_UserIdAndPost_PostId(
            user.getUserId(), postId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasUserLikedPost(Long postId) {

        User user = getLoggedInUser();
        getPost(postId);

        return likeRepo.existsByUser_UserIdAndPost_PostId(
            user.getUserId(), postId);
    }

    @Override
    @Transactional(readOnly = true)
    public long getLikeCount(Long postId) {

        getPost(postId);

        return likeRepo.countByPost_PostId(postId);
    }
}
