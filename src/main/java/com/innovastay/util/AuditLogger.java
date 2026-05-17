package com.innovastay.util;

import java.time.LocalDateTime;

public class AuditLogger {
    public void logAction(String actor, String action) {
        System.out.println("AUDIT: " + actor + " performed " + action + " at " + LocalDateTime.now());
    }
}
