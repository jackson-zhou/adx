package com.dezhong.adx.rtb.util;

import cn.hutool.core.date.DateUnit;

import java.util.Calendar;
import java.util.Date;

/**
 * 时间工具类
 *
 * @author by cjf on 2021/06/28.
 */
public class DateUtil extends cn.hutool.core.date.DateUtil {
    /**
     * 设定的开始投放时间和投放时段跟当前系统时间做比较
     *
     * @return flase 表示未到投放时间
     */
    public static boolean compareStartTimeAndPutTimeForNow(int[] timeArry) {
        Date dt = new Date();
        int weekday = calWeekDay(dt);
        int hour = calHour(dt);
        // 还没到开始时间,且还没到投放时间
        return ((timeArry[weekday] & (1 << hour)) != 0);
    }

    /**
     * 获取指定时间是星期几，
     */
    public static int calWeekDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.DAY_OF_WEEK) - 1;
    }

    /**
     * 获取指定时间的小时
     */
    public static int calHour(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.HOUR_OF_DAY);
    }


    /**
     * 比较两个时间差
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param unit 时间格式
     * @return 相差值
     */
    public static long between(String startTime, String endTime, DateUnit unit) {
        Date d1 = parse(startTime);
        Date d2 = parse(endTime);
        return between(d1, d2, unit);
    }

}
