package com.workintech.twitter.controller;
import com.workintech.twitter.dto.*;import com.workintech.twitter.entity.User;import com.workintech.twitter.service.CommentService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;import org.springframework.http.HttpStatus;import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/comment") @RequiredArgsConstructor public class CommentController{
 private final CommentService service;
 @PostMapping({"","/"}) @ResponseStatus(HttpStatus.CREATED) public CommentResponse create(@Valid @RequestBody CommentRequest r,@AuthenticationPrincipal User u){return service.create(r,u);}
 @PutMapping("/{id}") public CommentResponse update(@PathVariable Long id,@Valid @RequestBody CommentUpdateRequest r,@AuthenticationPrincipal User u){return service.update(id,r,u);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id,@AuthenticationPrincipal User u){service.delete(id,u);}
}