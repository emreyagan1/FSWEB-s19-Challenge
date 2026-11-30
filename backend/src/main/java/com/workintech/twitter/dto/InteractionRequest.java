package com.workintech.twitter.dto;
import jakarta.validation.constraints.NotNull;
public record InteractionRequest(@NotNull Long tweetId) {}