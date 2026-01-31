package com.codebygaurav.linkedin.posts_service.service;

import com.codebygaurav.linkedin.posts_service.entity.PostLike;
import com.codebygaurav.linkedin.posts_service.exception.BadRequestException;
import com.codebygaurav.linkedin.posts_service.exception.ResourceNotFoundException;
import com.codebygaurav.linkedin.posts_service.repository.PostLikeRepository;
import com.codebygaurav.linkedin.posts_service.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;

    public void likePost(Long postId, Long userId){
        log.info("Attempting to like the post with id: {}",postId);
        boolean exists = postRepository.existsById(postId);
        if(!exists) throw new ResourceNotFoundException("Post not found with id:"+postId);
        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId,postId);
        if (alreadyLiked) throw new BadRequestException("Cannot like the same post again");
        PostLike postLike = new PostLike();
        postLike.setPostId(postId);
        postLike.setUserId(userId);

        postLikeRepository.save(postLike);

        log.info("Post with id: {} like successfully",postId);
    }

    public void unLikePost(Long postId, Long userId) {
        log.info("Attempting to like the post with id: {}",postId);
        boolean exists = postRepository.existsById(postId);
        if(!exists) throw new ResourceNotFoundException("Post not found with id:"+postId);
        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId,postId);
        if (!alreadyLiked) throw new BadRequestException("Cannot unlike the post which is not liked");

        postLikeRepository.deleteByUserIdAndPostId(userId,postId);

        log.info("Post with id: {} unlike successfully",postId);
    }
}
