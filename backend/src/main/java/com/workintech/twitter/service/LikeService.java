package com.workintech.twitter.service;
import com.workintech.twitter.dto.InteractionRequest;import com.workintech.twitter.entity.*;import com.workintech.twitter.exception.*;import com.workintech.twitter.repository.*;import lombok.RequiredArgsConstructor;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor public class LikeService{
 private final TweetLikeRepository likes;private final TweetRepository tweets;
 @Transactional public String like(InteractionRequest r,User u){Tweet t=tweets.findById(r.tweetId()).orElseThrow(()->new ResourceNotFoundException("Tweet not found"));if(likes.existsByUser_IdAndTweet_Id(u.getId(),t.getId()))throw new BadRequestException("Tweet already liked");TweetLike l=new TweetLike();l.setUser(u);l.setTweet(t);likes.save(l);return "Tweet liked";}
 @Transactional public String dislike(InteractionRequest r,User u){TweetLike l=likes.findByUser_IdAndTweet_Id(u.getId(),r.tweetId()).orElseThrow(()->new ResourceNotFoundException("Like not found"));likes.delete(l);return "Like removed";}
}