import pymysql
import random
from datetime import date, timedelta

# ======================
# 数据库配置
# ======================
DB_CONFIG = {
    "host": "localhost",
    "port": 3306,
    "user": "root",
    "password": "123456",
    "database": "traffic",
    "charset": "utf8mb4"
}

# ======================
# 模拟数据
# ======================
ROADS = [
    "中山路", "解放大道", "人民路", "和平路", "建设路",
    "滨江大道", "高新大道", "机场高速", "环城路", "东风路"
]

EVENT_TYPES = ["事故", "施工", "拥堵", "管制", "抛洒物"]

DEVICES = [
    "摄像头-001", "摄像头-002", "雷达-001",
    "信号灯-001", "信号灯-002", "诱导屏-001"
]

# ======================
# 插入数据
# ======================
def insert_data():
    conn = pymysql.connect(**DB_CONFIG)
    cursor = conn.cursor()

    today = date.today()

    try:
        # -------- 拥堵数据（最近 7 天）--------
        congestion_sql = """
        INSERT INTO traffic_congestion (road_name, congestion_index, stat_date)
        VALUES (%s, %s, %s)
        """

        congestion_data = []
        for i in range(7):
            stat_date = today - timedelta(days=i)
            for road in ROADS:
                congestion_index = round(random.uniform(1.0, 5.0), 2)
                congestion_data.append(
                    (road, congestion_index, stat_date)
                )

        cursor.executemany(congestion_sql, congestion_data)
        print(f"插入 traffic_congestion：{len(congestion_data)} 条")

        # -------- 事件数据（最近 7 天）--------
        event_sql = """
        INSERT INTO traffic_event (event_type, stat_date)
        VALUES (%s, %s)
        """

        event_data = []
        for i in range(7):
            stat_date = today - timedelta(days=i)
            for _ in range(random.randint(5, 15)):
                event_type = random.choice(EVENT_TYPES)
                event_data.append((event_type, stat_date))

        cursor.executemany(event_sql, event_data)
        print(f"插入 traffic_event：{len(event_data)} 条")

        # -------- 设备数据（只插一次）--------
        device_sql = """
        INSERT INTO traffic_device (device_name, status)
        VALUES (%s, %s)
        """

        device_data = []
        for device in DEVICES:
            status = random.choice([0, 1])  # 0 异常，1 正常
            device_data.append((device, status))

        cursor.executemany(device_sql, device_data)
        print(f"插入 traffic_device：{len(device_data)} 条")

        conn.commit()

    except Exception as e:
        conn.rollback()
        print("出错了：", e)

    finally:
        cursor.close()
        conn.close()


if __name__ == "__main__":
    insert_data()
