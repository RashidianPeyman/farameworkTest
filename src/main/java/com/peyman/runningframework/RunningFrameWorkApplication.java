package com.peyman.runningframework;

import dev.peyman.framework.UserDetail;
import dev.peyman.spring.starter.common.LoggingFilter;
import org.apache.catalina.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class RunningFrameWorkApplication {

    @Autowired
    AuthService authService;
    private static final Logger logger = LoggerFactory.getLogger(RunningFrameWorkApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(RunningFrameWorkApplication.class, args);
    }

    @GetMapping("/test")
    public void test(@AuthenticationPrincipal UserDetail user) {
        logger.info(" test message has comming ");
        System.out.println(user.username() + "  data comes here and dont affected of spring security");
    }

    @GetMapping("/auth/")
    public String authentication() {
        return authService.login("nima", "admin");
    }
}
