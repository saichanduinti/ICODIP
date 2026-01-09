package com.company.platform.ICODIP.auth;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenBlacklistService {

    private final Map<String, Instant> blacklist = new ConcurrentHashMap<>();

    public void blacklist(String token) {
        blacklist.put(token, Instant.now());
    }

    public boolean isBlacklisted(String token) {
        return blacklist.containsKey(token);
    }
}
