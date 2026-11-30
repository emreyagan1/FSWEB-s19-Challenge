package com.workintech.twitter.dto;
import java.time.LocalDateTime;
public record TweetResponse(Long id,String content,Long userId,String username,LocalDateTime createdAt,long likes,long comments,long retweets) {}