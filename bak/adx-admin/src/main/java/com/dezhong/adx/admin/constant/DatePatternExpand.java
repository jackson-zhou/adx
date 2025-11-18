package com.dezhong.adx.admin.constant;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.format.FastDateFormat;

/**
 * @author by cjf on 2021/04/23.
 */
public class DatePatternExpand extends DatePattern {
    /**
     * 标准日期格式：yyyyMM
     */
    public static final String PURE_DATETIME_HOUR = "yyyyMM";
    /**
     * 标准日期格式：yyyy-MM-dd HH:mm:ss
     */
    public static final String PURE_DATETIME_HOUR_PATTERN_SS = "yyyy-MM-dd HH:mm:ss";
    /**
     * 标准日期格式：yyyyMMdd
     */
    public static final String PURE_DATETIME_HOUR_DD = "yyyyMMdd";
    /**
     * 标准日期格式：yyyyMMddHH
     */
    public static final String PURE_DATETIME_HOUR_PATTERN = "yyyyMMddHH";

    /**
     * 标准日期格式：yyyyMMddHHmm
     */
    public static final String PURE_DATETIME_MINUTES_PATTERN = "yyyyMMddHHmm";

    /**
     * 标准日期格式 {@link FastDateFormat}：yyyyMMddHH
     */
    public static final FastDateFormat PURE_DATETIME_HOUR_FORMAT = FastDateFormat.getInstance(PURE_DATETIME_HOUR_PATTERN);
}


