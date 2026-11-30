package com.workintech.twitter.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.NoArgsConstructor; import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.time.LocalDateTime; import java.util.Collection; import java.util.List;
@Getter @Setter @NoArgsConstructor @Entity @Table(name="users")
public class User implements UserDetails {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(min=2,max=40) @Column(nullable=false,unique=true,length=40) private String displayName;
 @NotBlank @Email @Column(nullable=false,unique=true,length=120) private String email;
 @NotBlank @Column(nullable=false) private String password;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
 @Override public Collection<? extends GrantedAuthority> getAuthorities(){return List.of(new SimpleGrantedAuthority("ROLE_USER"));}
 @Override public String getUsername(){return email;}
 @Override public boolean isAccountNonExpired(){return true;}
 @Override public boolean isAccountNonLocked(){return true;}
 @Override public boolean isCredentialsNonExpired(){return true;}
 @Override public boolean isEnabled(){return true;}
}