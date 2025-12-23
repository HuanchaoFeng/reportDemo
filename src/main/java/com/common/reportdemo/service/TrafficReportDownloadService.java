package com.common.reportdemo.service;

import com.common.reportdemo.mapper.TrafficDailyReportMapper;
import com.common.reportdemo.model.LoginUser;
import com.common.reportdemo.model.TrafficDailyReport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrafficReportDownloadService {

    private final TrafficDailyReportMapper reportMapper;

    public TrafficDailyReport checkAndGetReport(Long reportId, LoginUser user) {

        TrafficDailyReport report = reportMapper.selectById(reportId);
        if (report == null) {
            throw new RuntimeException("报表不存在");
        }

        if (report.getStatus() != 1) {
            throw new RuntimeException("报表未生成成功");
        }

        if (user.getUserLevel() < report.getReportLevel()) {
            throw new RuntimeException("无权限下载该报表");
        }

        return report;
    }
}

