package com.company.platform.ICODIP.security;

import java.util.Set;

public class AuthenticatedUser {

    private final Long id;
    private final String username;
    private final Set<String> roles;

    public AuthenticatedUser(Long id, String username, Set<String> roles) {
        this.id = id;
        this.username = username;
        this.roles = roles;
    }

    public Long getId() { return id; }

    public String getUsername() { return username; }

    public Set<String> getRoles() { return roles; }

    public boolean hasRole(String role) { return roles.contains(role); }
}
