package com.dezhong.adx.admin.util;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * @author by cjf on 2021/08/06.
 */
public class DateUtil extends cn.hutool.core.date.DateUtil {

    /**
     * 获取多个时间内在时间范围内的其他时间
     *
     * @param data      多个时间(格式：yyyyMMdd)
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param format    返回时间格式（yyyyMMdd）
     * @return 差集
     */
    public static Set<String> subtractionDay(Set<String> data, String startTime, String endTime, String format) {
        Set<String> result = new HashSet<>();
        DateTime time = parse(startTime);
        result.add(time.toString(format));

        long countDay = gapDateDay(startTime, endTime);
        for (int i = 0; i < countDay; i++) {
            time = offsetDay(time, 1);
            result.add(time.toString(format));
        }
        result.removeAll(data);
        return result;
    }

    /**
     * 比较两个时间差（日）
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 相差几日
     */
    public static long gapDateDay(String startTime, String endTime) {
        Date d1 = parse(startTime);
        Date d2 = parse(endTime);
        return between(d1, d2, DateUnit.DAY);
    }

    public static String gatDateString(Date date, String pattern) {
        SimpleDateFormat format;
        if (StringUtil.hasText(pattern)){
            format = new SimpleDateFormat(pattern);
        } else {
            format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return format.format(date);
    }


}
