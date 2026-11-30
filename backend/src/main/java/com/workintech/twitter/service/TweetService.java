package com.workintech.twitter.service;
import com.workintech.twitter.dto.*;import com.workintech.twitter.entity.*;import com.workintech.twitter.exception.*;import com.workintech.twitter.repository.*;import lombok.RequiredArgsConstructor;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.List;
@Service @RequiredArgsConstructor public class TweetService{
 private final TweetRepository tweets;private final TweetLikeRepository likes;private final CommentRepository comments;private final RetweetRepository retweets;
 @Transactional public TweetResponse create(TweetRequest r,User u){Tweet t=new Tweet();t.setContent(r.content());t.setUser(u);return dto(tweets.save(t));}
 @Transactional(readOnly=true) public List<TweetResponse> findByUserId(Long id){return tweets.findAllByUser_IdOrderByCreatedAtDesc(id).stream().map(this::dto).toList();}
 @Transactional(readOnly=true) public TweetResponse findById(Long id){return dto(get(id));}
 @Transactional public TweetResponse update(Long id,TweetRequest r,User u){Tweet t=get(id);owner(t,u);t.setContent(r.content());return dto(tweets.save(t));}
 @Transactional public void delete(Long id,User u){Tweet t=get(id);owner(t,u);comments.deleteByTweet_Id(id);likes.deleteByTweet_Id(id);retweets.deleteByTweet_Id(id);tweets.delete(t);}
 private Tweet get(Long id){return tweets.findById(id).orElseThrow(()->new ResourceNotFoundException("Tweet not found: "+id));}
 private void owner(Tweet t,User u){if(!t.getUser().getId().equals(u.getId()))throw new ForbiddenException("Only the tweet owner can modify this tweet");}
 private TweetResponse dto(Tweet t){Long id=t.getId();return new TweetResponse(id,t.getContent(),t.getUser().getId(),t.getUser().getDisplayName(),t.getCreatedAt(),likes.countByTweet_Id(id),comments.countByTweet_Id(id),retweets.countByTweet_Id(id));}
}