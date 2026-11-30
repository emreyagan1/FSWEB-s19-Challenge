package com.workintech.twitter.dto;
import java.time.LocalDateTime;
public record CommentResponse(Long id,String content,Long tweetId,Long userId,String username,LocalDateTime createdAt) {}