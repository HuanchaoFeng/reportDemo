package com.common.reportdemo.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TrafficEvent {
    private Long id;
    private String eventType;
    private LocalDate statDate;
}
