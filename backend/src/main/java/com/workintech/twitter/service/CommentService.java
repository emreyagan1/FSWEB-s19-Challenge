package com.workintech.twitter.service;
import com.workintech.twitter.dto.*;import com.workintech.twitter.entity.*;import com.workintech.twitter.exception.*;import com.workintech.twitter.repository.*;import lombok.RequiredArgsConstructor;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor public class CommentService{
 private final CommentRepository comments;private final TweetRepository tweets;
 @Transactional public CommentResponse create(CommentRequest r,User u){Tweet t=tweets.findById(r.tweetId()).orElseThrow(()->new ResourceNotFoundException("Tweet not found"));Comment c=new Comment();c.setTweet(t);c.setUser(u);c.setContent(r.content());return dto(comments.save(c));}
 @Transactional public CommentResponse update(Long id,CommentUpdateRequest r,User u){Comment c=get(id);if(!c.getUser().getId().equals(u.getId()))throw new ForbiddenException("Only the comment author can update this comment");c.setContent(r.content());return dto(comments.save(c));}
 @Transactional public void delete(Long id,User u){Comment c=get(id);boolean commentOwner=c.getUser().getId().equals(u.getId());boolean tweetOwner=c.getTweet().getUser().getId().equals(u.getId());if(!commentOwner&&!tweetOwner)throw new ForbiddenException("Only the comment author or tweet owner can delete this comment");comments.delete(c);}
 private Comment get(Long id){return comments.findById(id).orElseThrow(()->new ResourceNotFoundException("Comment not found: "+id));}
 private CommentResponse dto(Comment c){return new CommentResponse(c.getId(),c.getContent(),c.getTweet().getId(),c.getUser().getId(),c.getUser().getDisplayName(),c.getCreatedAt());}
}