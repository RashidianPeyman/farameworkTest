package com.peyman.runningframework;

import dev.peyman.framework.UserStatusChecker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class UserChecker implements UserStatusChecker {

    @Override
    public boolean isUserValid(String username) {
        return true;
      /*  return userRepository.findByUsername(username)
                .map(user -> !user.isBanned()) // اگر بن نبود true برگردان
                .orElse(false)*/
    }
}
