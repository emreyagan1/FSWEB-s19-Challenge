package com.workintech.twitter.service;
import com.workintech.twitter.dto.InteractionRequest;import com.workintech.twitter.entity.*;import com.workintech.twitter.exception.*;import com.workintech.twitter.repository.*;import lombok.RequiredArgsConstructor;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor public class RetweetService{
 private final RetweetRepository retweets;private final TweetRepository tweets;
 @Transactional public String create(InteractionRequest r,User u){Tweet t=tweets.findById(r.tweetId()).orElseThrow(()->new ResourceNotFoundException("Tweet not found"));if(retweets.existsByUser_IdAndTweet_Id(u.getId(),t.getId()))throw new BadRequestException("Tweet already retweeted");Retweet rt=new Retweet();rt.setTweet(t);rt.setUser(u);retweets.save(rt);return "Tweet retweeted";}
 @Transactional public void delete(Long id,User u){Retweet rt=retweets.findById(id).orElseThrow(()->new ResourceNotFoundException("Retweet not found"));if(!rt.getUser().getId().equals(u.getId()))throw new ForbiddenException("Only the retweet author can remove this retweet");retweets.delete(rt);}
}