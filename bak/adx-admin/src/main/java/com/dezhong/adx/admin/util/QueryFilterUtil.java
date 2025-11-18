package com.dezhong.adx.admin.util;

import java.time.LocalDate;

/**
 * @author by szl on 2024/7/3 10:32.
 */
public class QueryFilterUtil {
    /**
     * 判断是否跨年
     * @param startTime String
     * @param endTime String
     * @return Boolean
     * true 等于跨年查询
     */
    public static Boolean queryCrossYear(String startTime, String endTime){
        return !startTime.substring(0, 4).equals(endTime.substring(0, 4));
    }
    
    public static String queryThenYear(String startTime, String endTime){
        String thenYear = String.valueOf(LocalDate.now().getYear());
        if (startTime.substring(0, 4).equals(thenYear) && endTime.substring(0, 4).substring(0, 4).equals(thenYear)){
            return "";
        }
        return "_" + startTime.substring(0, 4);
    }
}
