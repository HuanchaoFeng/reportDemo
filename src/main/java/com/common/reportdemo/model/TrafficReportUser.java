package com.common.reportdemo.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TrafficReportUser {

    private Long id;
    private Long reportId;
    private Long userId;
    private Integer hasRead;
    private LocalDateTime createTime;
}

