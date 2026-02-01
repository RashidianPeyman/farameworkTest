package com.peyman.runningframework;

import dev.peyman.framework.RequestSessionTracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class LoginTracker implements RequestSessionTracker {

   /* @Autowired
    private UserSessionRepository sessionRepository; // دیتابیس ماژول*/

    @Override
    public void trackSession(String username, String userAgent, String remoteIp, String token) {

        UserSession session = new UserSession(username, userAgent, remoteIp, LocalDateTime.now());


        // sessionRepository.save(session);
    }
}