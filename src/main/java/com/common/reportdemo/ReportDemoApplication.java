package com.common.reportdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReportDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReportDemoApplication.class, args);
	}

}
