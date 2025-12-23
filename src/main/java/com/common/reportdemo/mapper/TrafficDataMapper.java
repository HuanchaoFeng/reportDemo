package com.common.reportdemo.mapper;

import com.common.reportdemo.model.TrafficCongestion;
import com.common.reportdemo.model.TrafficDailyReport;
import com.common.reportdemo.model.TrafficDevice;
import com.common.reportdemo.model.TrafficEvent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface TrafficDataMapper {

    List<TrafficCongestion> selectTop10Congestion(@Param("date") LocalDate date);

    List<TrafficEvent> selectEvents(@Param("date") LocalDate date);

    List<TrafficDevice> selectAllDevices();
}


