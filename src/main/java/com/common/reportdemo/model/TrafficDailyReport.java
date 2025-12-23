package com.common.reportdemo.model;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TrafficDailyReport {

    private Long id;
    private LocalDate reportDate;
    private String reportName;
    private Integer reportLevel;
    private String filePath;
    private Integer status;
    private LocalDateTime createTime;
}

