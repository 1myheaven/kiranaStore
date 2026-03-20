package in.sp.main.service.impl;

import in.sp.main.entity.AdminUser;
import in.sp.main.repository.AdminUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Loads admin user details for Spring Security authentication.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AdminUserRepository adminUserRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminUser admin = adminUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Admin user not found: " + username));

        return new User(
                admin.getUsername(),
                admin.getPassword(),
                admin.isActive(),
                true, true, true,
                List.of(new SimpleGrantedAuthority(admin.getRole()))
        );
    }
}
