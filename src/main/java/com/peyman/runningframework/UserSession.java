package com.peyman.runningframework;

import java.time.LocalDateTime;


public record UserSession(String username, String device, String remoteId,
                          LocalDateTime date) implements UserSessionRepository {

}
