package com.dezhong.adx.admin.util;

import java.util.Calendar;

/**
 * @author Szl
 * @date 2021/12/22 11:07
 */
public class MorningTimerUtil {
    public static Long getZeroPointS(){
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.MILLISECOND, 0);

        return (cal.getTimeInMillis() - System.currentTimeMillis()) / 1000;
    }
}
