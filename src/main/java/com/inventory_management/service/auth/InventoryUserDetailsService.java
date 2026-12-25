package com.inventory_management.service.auth;

import com.inventory_management.constants.UserStatus;
import com.inventory_management.entity.User;
import com.inventory_management.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class InventoryUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public InventoryUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String emailAddress) throws UsernameNotFoundException {
        User user = userRepository.findByEmailAddressIgnoreCase(emailAddress)
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email or password"));

        boolean active = UserStatus.ACTIVE.name().equalsIgnoreCase(user.getStatus());
        var authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName().name()))
                .toList();

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmailAddress().toLowerCase(Locale.ROOT))
                .password(user.getPassword())
                .authorities(authorities)
                .disabled(!active)
                .build();
    }
}
