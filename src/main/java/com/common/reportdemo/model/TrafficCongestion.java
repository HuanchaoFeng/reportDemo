package com.common.reportdemo.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TrafficCongestion {
    private Long id;
    private String roadName;
    private BigDecimal congestionIndex;
    private LocalDate statDate;
}

