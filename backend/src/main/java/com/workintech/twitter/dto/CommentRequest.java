package com.workintech.twitter.dto;
import jakarta.validation.constraints.*;
public record CommentRequest(@NotNull Long tweetId,@NotBlank @Size(max=500) String content) {}