package com.common.reportdemo.service;

import com.common.reportdemo.config.ReportProperties;
import com.common.reportdemo.mapper.TrafficDailyReportMapper;
import com.common.reportdemo.mapper.TrafficDataMapper;
import com.common.reportdemo.model.TrafficCongestion;
import com.common.reportdemo.model.TrafficDailyReport;
import com.common.reportdemo.model.TrafficDevice;
import com.common.reportdemo.model.TrafficEvent;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileOutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class TrafficDailyReportService {

    private final TrafficDataMapper dataMapper;
    private final TrafficDailyReportMapper reportMapper;
    private final ReportProperties reportProperties;

    @Transactional
    public void generateDailyReport(LocalDate date) {

        // 防止重复生成
        if (reportMapper.selectByDate(date) != null) {
            return;
        }

        // 查数据
        List<TrafficCongestion> congestion =
                dataMapper.selectTop10Congestion(date);
        List<TrafficEvent> events =
                dataMapper.selectEvents(date);
        List<TrafficDevice> devices =
                dataMapper.selectAllDevices();

        // 生成 Excel
        String filePath = exportExcel(date, congestion, events, devices);

        // 写报表表
        TrafficDailyReport report = new TrafficDailyReport();
        report.setReportDate(date);
        report.setReportName("智慧交通日报-" + date);
        report.setReportLevel(3);
        report.setFilePath(filePath);
        report.setStatus(1);
        report.setCreateTime(LocalDateTime.now());

        reportMapper.insert(report);
    }

    /**
     *  这里只做了一个数据写入
     */
    private String exportExcel(LocalDate date,
                               List<TrafficCongestion> congestion,
                               List<TrafficEvent> events,
                               List<TrafficDevice> devices) {

        Path baseDir = Paths.get(reportProperties.getBasePath());
        if (!baseDir.toFile().exists()) {
            baseDir.toFile().mkdirs();
        }
        Path filePath = baseDir.resolve("daily-" + date + ".xlsx");

        try (Workbook wb = new XSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(filePath.toFile())) {

            Sheet sheet = wb.createSheet("日报");
            int row = 0;

            sheet.createRow(row++).createCell(0)
                    .setCellValue("智慧交通日报 " + date);

            sheet.createRow(row++).createCell(0)
                    .setCellValue("拥堵路段 Top10");

            for (TrafficCongestion c : congestion) {
                Row r = sheet.createRow(row++);
                r.createCell(0).setCellValue(c.getRoadName());
                r.createCell(1).setCellValue(c.getCongestionIndex().doubleValue());
            }

            wb.write(fos);
            return filePath.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
