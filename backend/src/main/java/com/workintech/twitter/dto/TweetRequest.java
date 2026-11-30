package com.workintech.twitter.dto;
import jakarta.validation.constraints.*;
public record TweetRequest(@NotBlank @Size(max=280) String content) {}