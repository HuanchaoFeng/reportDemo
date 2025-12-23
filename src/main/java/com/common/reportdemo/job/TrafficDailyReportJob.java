package com.common.reportdemo.job;

import com.common.reportdemo.service.TrafficDailyReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Slf4j
public class TrafficDailyReportJob {

    @Autowired
    private TrafficDailyReportService reportService;

    //    @Scheduled(cron = "0 * * * * ?")
    @Scheduled(cron = "0 0 0 * * ?")
    public void generateDailyReport() {
            log.info("定时任务开始生成智慧交通运行日报");

            try {
                reportService.generateDailyReport(LocalDate.now().minusDays(1));
            } catch (Exception e) {
                log.error("定时任务生成日报失败", e);
            }
        }
    }
