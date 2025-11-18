package com.dezhong.adx.admin.service.wrapper.report;

import org.springframework.util.StringUtils;

import java.util.Objects;

public interface ClickhouseConfigService {

    /**
     * 判断是否查询 clickhouse 数据库
     * @return true 是
     */
    static boolean isClickhouseDB(String reportDbType) {
        if (StringUtils.hasText(reportDbType)) {
            return Objects.equals(reportDbType, "clickhouse");
        }
        return false;
    }

    /**
     * 是否测试环境
     * @return true 是
     */
    static boolean isTest(String active) {
        if (StringUtils.hasText(active)) {
            return Objects.equals(active, "test");
        }
        return true;
    }

}
