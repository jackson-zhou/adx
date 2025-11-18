package com.dezhong.adx.admin.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Created by Szl on 2021/10/13 17:23
 */
public class DateJudgeUtil {
    public static Integer DateJudge(String startTime ,String endTime) throws ParseException {
        int a = 0;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date1 = format.parse(endTime);
        Date date2 = format.parse(startTime);
        return a = (int) ((date1.getTime() - date2.getTime()) / (1000*3600*24));
    }
}
