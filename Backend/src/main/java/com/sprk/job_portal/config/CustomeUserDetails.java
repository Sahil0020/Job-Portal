package com.sprk.job_portal.config;

import com.sprk.job_portal.entity.User;
import com.sprk.job_portal.entity.UserRole;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomeUserDetails implements UserDetails {
    private String password;
    private String username;
    private Collection<? extends GrantedAuthority> authorities;
    public CustomeUserDetails(User user){
        this.password=user.getPassword();
        this.username=user.getEmail();
        this.authorities=createAuthorites(user.getRole());
    }

    private Collection<? extends GrantedAuthority> createAuthorites(UserRole role) {
        return  List.of(new SimpleGrantedAuthority("ROLE_"+role));

    }



    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }
}
