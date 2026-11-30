package com.workintech.twitter.security;
import com.workintech.twitter.repository.UserRepository;import lombok.RequiredArgsConstructor;import org.springframework.security.core.userdetails.*;import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor public class UserDetailsServiceImpl implements UserDetailsService{
 private final UserRepository users;
 @Override public UserDetails loadUserByUsername(String email){return users.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found"));}
}