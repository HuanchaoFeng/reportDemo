package com.common.reportdemo.controller;

import com.common.reportdemo.mapper.TrafficDailyReportMapper;
import com.common.reportdemo.model.LoginUser;
import com.common.reportdemo.model.TrafficDailyReport;
import com.common.reportdemo.service.TrafficReportDownloadService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.*;
import java.nio.file.Files;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {

    private final TrafficReportDownloadService downloadService;

    @GetMapping("/download/{id}")
    public void download(@PathVariable("id") Long reportId,
                         HttpServletResponse response) {

        // 模拟当前登录用户
        LoginUser user = getCurrentUser();

        TrafficDailyReport report =
                downloadService.checkAndGetReport(reportId, user);

        File file = new File(report.getFilePath());
        if (!file.exists()) {
            throw new RuntimeException("报表文件不存在");
        }

        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=\"" + file.getName() + "\"");

        try (InputStream in = new FileInputStream(file);
             OutputStream out = response.getOutputStream()) {

            in.transferTo(out);
            out.flush();

        } catch (IOException e) {
            throw new RuntimeException("下载失败", e);
        }
    }


    private LoginUser getCurrentUser() {
        LoginUser user = new LoginUser();
        user.setUserId(1001L);
        user.setUserLevel(3); // 领导
        return user;
    }
}

