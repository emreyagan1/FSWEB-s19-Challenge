package com.workintech.twitter.controller;
import com.workintech.twitter.dto.InteractionRequest;import com.workintech.twitter.entity.User;import com.workintech.twitter.service.RetweetService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;import org.springframework.http.HttpStatus;import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/retweet") @RequiredArgsConstructor public class RetweetController{
 private final RetweetService service;
 @PostMapping({"","/"}) @ResponseStatus(HttpStatus.CREATED) public String create(@Valid @RequestBody InteractionRequest r,@AuthenticationPrincipal User u){return service.create(r,u);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id,@AuthenticationPrincipal User u){service.delete(id,u);}
}