package com.zest.productapi.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuditService {

    @Async
    public void logAction(String message) {
        log.info("AUDIT: {}", message);
    }
}
