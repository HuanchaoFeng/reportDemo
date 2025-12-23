package com.common.reportdemo.mapper;

import com.common.reportdemo.model.TrafficDailyReport;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;


@Mapper
public interface TrafficDailyReportMapper {

    void insert(TrafficDailyReport report);

    TrafficDailyReport selectByDate(@Param("date") LocalDate date);

    TrafficDailyReport selectById(@Param("id") Long id);
}
