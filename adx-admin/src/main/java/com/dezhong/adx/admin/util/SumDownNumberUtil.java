package com.dezhong.adx.admin.util;

/**
 * @author Szl
 * @date 2021/11/30 16:35
 */
public class SumDownNumberUtil {
    public static String getDownNumber(String str) {
        int length = str.length();
        String substring = "";
        if (length == 4) {
            substring = str.charAt(0) + "千多人下载";
        } else if (length == 5) {
            substring = str.charAt(0) + "万多人下载";
        } else if (length == 6) {
            substring = str.substring(0, 2) + "万多人下载";
        } else if (length == 7) {
            substring = str.substring(0, 3) + "万多人下载";
        } else if (length == 8) {
            substring = str.substring(0, 4) + "万多人下载";
        } else if (length == 9) {
            substring = str.charAt(0) + "亿多人下载";
        } else if (length == 10) {
            substring = str.substring(0, 2) + "亿多人下载";
        }
        return substring;
    }
}
