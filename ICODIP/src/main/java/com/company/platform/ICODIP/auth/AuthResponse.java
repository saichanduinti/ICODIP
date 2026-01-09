package com.company.platform.ICODIP.auth;

import com.company.platform.ICODIP.security.AuthenticatedUser;

public class AuthResponse {

    private final String accessToken;
    private final AuthenticatedUser user;

    public AuthResponse(String accessToken, AuthenticatedUser user) {
        this.accessToken = accessToken;
        this.user = user;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public AuthenticatedUser getUser() {
        return user;
    }
}
