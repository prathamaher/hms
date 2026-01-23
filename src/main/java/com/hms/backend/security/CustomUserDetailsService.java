/*
 * package com.hms.backend.security;
 * 
 * import java.util.Collection;
 * 
 * import org.jspecify.annotations.Nullable; import
 * org.springframework.security.core.GrantedAuthority; import
 * org.springframework.security.core.userdetails.UserDetails; import
 * org.springframework.security.core.userdetails.UserDetailsService; import
 * org.springframework.security.core.userdetails.UsernameNotFoundException;
 * import org.springframework.stereotype.Service;
 * 
 * import com.hms.backend.entities.User; import
 * com.hms.backend.repository.UserRepository;
 * 
 * import jakarta.transaction.Transactional; import
 * lombok.RequiredArgsConstructor;
 * 
 * @Service
 * 
 * @Transactional
 * 
 * @RequiredArgsConstructor public class CustomUserDetailsService implements
 * UserDetailsService {
 * 
 * private final UserRepository userRepository;
 * 
 * @Override public UserDetails loadUserByUsername(String email) throws
 * UsernameNotFoundException { User user = userRepository.findByEmail(email)
 * .orElseThrow(() -> new UsernameNotFoundException("User not found")); return
 * new CustomUserDetails(user); }
 * 
 * }
 */