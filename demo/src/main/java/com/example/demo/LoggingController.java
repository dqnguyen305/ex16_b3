package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/logging")
public class LoggingController {

    private static final Logger logger = LoggerFactory.getLogger(LoggingController.class);

    @GetMapping("/exception")
    public String logException() {
        try {
            throw new IllegalStateException("Sample exception for JSON logging");
        } catch (IllegalStateException exception) {
            logger.error("Exception log test", exception);
            return "Exception logged as JSON";
        }
    }
}
