package com.peyman.runningframework;

import dev.peyman.framework.JwtService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final JwtService jwtService;

    public AuthService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public String login(String username, String password) {
        // ۱. اینجا یوزر را در دیتابیس چک کنید
        // ۲. اگر معتبر بود، توکن بسازید:
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", "ADMIN");

        return jwtService.generateToken(username, claims);
    }
}