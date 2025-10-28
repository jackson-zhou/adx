package com.dezhong.adx.rtb.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author by wenfang.shen on 2023/3/17
 */
public class NumberUtil {

    // 判断一个字符串是否含有数字
    public static boolean hasDigit(String content) {
        boolean flag = false;
        Pattern p = Pattern.compile(".*\\d+.*");
        Matcher m = p.matcher(content);
        if (m.matches()) {
            flag = true;
        }
        return flag;
    }

    // 判断一个字符串是否都为数字
    public static boolean isDigit(String strNum) {
        Pattern pattern = Pattern.compile("[0-9]{1,}");
        Matcher matcher = pattern.matcher((CharSequence) strNum);
        return matcher.matches();
    }

    /** 使用正则表达式匹配正数或负数 */
    public static boolean isNumber(String strNum) {
        return strNum.matches("^[+-]?\\d+(\\.\\d+)?$");
    }


    /** num1 <= num2*/
    public static boolean num1ltNum2(String num1, String num2) {
        int result = num1.compareTo(num2);
        if (result > 0) {
            return false;
        }
        return true;
    }

    /** num1 >= num2*/
    public static boolean num1gtNum2(String num1, String num2) {
        int result = num1.compareTo(num2);
        if (result < 0) {
            return false;
        }
        return true;
    }



    public static boolean isFloat(String str) {
        return str.contains(".");
    }
}
