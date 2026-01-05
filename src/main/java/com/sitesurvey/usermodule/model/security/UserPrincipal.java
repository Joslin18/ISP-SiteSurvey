package com.sitesurvey.usermodule.model.security;

import com.sitesurvey.usermodule.model.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UserPrincipal implements UserDetails {

    private final User user;

    public UserPrincipal(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getEmail(); // consistent with LoginRequest
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // can be replaced with user-specific logic
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // can be replaced with user-specific logic
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // can be replaced with user-specific logic
    }

    @Override
    public boolean isEnabled() {
        return user.isActive(); // assumes your User entity has an 'active' field
    }
}