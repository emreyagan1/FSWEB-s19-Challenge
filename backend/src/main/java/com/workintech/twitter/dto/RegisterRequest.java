package com.workintech.twitter.dto;
import jakarta.validation.constraints.*;
public record RegisterRequest(@NotBlank @Size(min=2,max=40) String username,@NotBlank @Email String email,@NotBlank @Size(min=8,max=72) String password) {}