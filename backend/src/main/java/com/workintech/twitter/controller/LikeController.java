package com.workintech.twitter.controller;
import com.workintech.twitter.dto.InteractionRequest;import com.workintech.twitter.entity.User;import com.workintech.twitter.service.LikeService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor public class LikeController{
 private final LikeService service;
 @PostMapping({"/like","/like/"}) public String like(@Valid @RequestBody InteractionRequest r,@AuthenticationPrincipal User u){return service.like(r,u);}
 @PostMapping({"/dislike","/dislike/"}) public String dislike(@Valid @RequestBody InteractionRequest r,@AuthenticationPrincipal User u){return service.dislike(r,u);}
}