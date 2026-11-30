package com.workintech.twitter.controller;
import com.workintech.twitter.dto.*;import com.workintech.twitter.entity.User;import com.workintech.twitter.service.TweetService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;import org.springframework.http.HttpStatus;import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/tweet") @RequiredArgsConstructor public class TweetController{
 private final TweetService service;
 @PostMapping({"","/"}) @ResponseStatus(HttpStatus.CREATED) public TweetResponse create(@Valid @RequestBody TweetRequest r,@AuthenticationPrincipal User u){return service.create(r,u);}
 @GetMapping("/findByUserId") public List<TweetResponse> findByUserId(@RequestParam Long userId){return service.findByUserId(userId);}
 @GetMapping("/findById") public TweetResponse findById(@RequestParam Long id){return service.findById(id);}
 @PutMapping("/{id}") public TweetResponse update(@PathVariable Long id,@Valid @RequestBody TweetRequest r,@AuthenticationPrincipal User u){return service.update(id,r,u);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id,@AuthenticationPrincipal User u){service.delete(id,u);}
}