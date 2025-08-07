package com.vinukavinnath.demo_logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
@EnableScheduling
public class DemoLoggerApplication {

	private static final Logger logger = LoggerFactory.getLogger(DemoLoggerApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(DemoLoggerApplication.class, args);
	}

	@Scheduled(fixedRateString = "${app.log.interval:30000}")
	public void logMessage() {
		logger.info("Hello from 12-Factor Logger! Timestamp: {}", System.currentTimeMillis());
	}
}
