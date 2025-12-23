CREATE TABLE traffic_daily_report (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    report_date DATE NOT NULL COMMENT '报表日期',
    report_name VARCHAR(128) NOT NULL COMMENT '报表名称',
    report_level TINYINT NOT NULL COMMENT '报表级别',
    file_path VARCHAR(512) NOT NULL COMMENT '文件路径',
    status TINYINT NOT NULL COMMENT '0生成中 1成功 2失败',
    create_time DATETIME NOT NULL,
    UNIQUE KEY uk_report_date (report_date)
);

CREATE TABLE traffic_congestion (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    road_name VARCHAR(64),
    congestion_index DECIMAL(5,2),
    stat_date DATE
);

CREATE TABLE traffic_event (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    event_type VARCHAR(32),
    stat_date DATE
);

CREATE TABLE traffic_device (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_name VARCHAR(64),
    status TINYINT
);
