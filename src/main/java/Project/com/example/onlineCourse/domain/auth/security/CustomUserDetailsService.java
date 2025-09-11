package Project.com.example.onlineCourse.domain.auth.security;

import Project.com.example.onlineCourse.domain.entity.Role;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.entity.UserRole;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user = userRepository.findByEmail(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

    List<GrantedAuthority> authorities = user.getRole().stream()
            .map(UserRole::getRole)
            .map(Role::getName)
            .map(roleName -> new SimpleGrantedAuthority(roleName.toUpperCase()))
            .collect(Collectors.toList());

    return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .authorities(authorities)
            .build();

  }
}
