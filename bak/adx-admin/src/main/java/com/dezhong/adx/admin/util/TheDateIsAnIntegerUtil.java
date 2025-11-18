package com.dezhong.adx.admin.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Szl
 * @date 2021/12/23 10:44
 */
public class TheDateIsAnIntegerUtil {
    /**
     * 参数传入格式 字符串 格式为 yyyy-MM-dd
     * @param date dateToInt
     * @return Integer
     * @throws ParseException dateToInt
     */
    public Integer dateToInt(String date) throws ParseException {
        //yyyy-MM-dd
//        String string = "2020-02-01";
        // yyyy-MM-dd转yyyyMMdd
        Date format2 = null;
        format2 = new SimpleDateFormat("yyyy-MM-dd").parse(date);
        String shortDate = new SimpleDateFormat("yyyyMMdd").format(format2);
        return Integer.parseInt(shortDate);
//        System.out.println("yyyy-MM-dd转yyyyMMdd:"+shortDate);
    }

    /**
     * 传入格式为 20211222
     * @param date Integer
     * @return String
     */
    public String intToDate(Integer date) throws ParseException {

        //yyyyMMdd
//        String str = "20200201";
        // yyyyMMdd转yyyy-MM-dd
        Date format1 = null;
        format1 = new SimpleDateFormat("yyyyMMdd").parse(date.toString());
        String longDate = new SimpleDateFormat("yyyy-MM-dd").format(format1);
        return longDate;
//        System.out.println("yyyyMMdd转yyyy-MM-dd:"+longDate);
    }
}
