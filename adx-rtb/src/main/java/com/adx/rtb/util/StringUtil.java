package com.adx.rtb.util;

import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/**
 * 字符串工具类
 * 迁移自旧代码的 StringUtil
 */
public class StringUtil {
    private static final Pattern numPattern = Pattern.compile("^([-+])?\\d+$");
    private static final Pattern positiveNumPattern = Pattern.compile("^[1-9][0-9]*$");

    /**
     * 判断字段是否为空，否默认返回值 ""
     */
    public static String checkNull(String data) {
        if ((StringUtils.hasText(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return "";
        }
        return data;
    }

    /**
     * 判断字段是否为空，否默认返回值 ""
     */
    public static String checkNull(Object data) {
        if (data == null) {
            return "";
        }
        return data.toString();
    }

    /**
     * 判断字段是否为int，否默认返回值 0
     */
    public static int checkInt(String data) {
        if ((StringUtils.hasText(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return 0;
        }
        try {
            return Integer.parseInt(data);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 判断字段是否为int，小于0返回0
     */
    public static int checkPositiveNum(String data) {
        if ((StringUtils.hasText(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return 0;
        }
        try {
            int num = Integer.parseInt(data);
            return num > 0 ? num : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 判断字段是否为int，可以为负数
     */
    public static int checkNum(String data) {
        if ((StringUtils.hasText(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return 0;
        }
        try {
            return Integer.parseInt(data);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 生成md5
     */
    public static String createMd5(String data) {
        if (StringUtils.hasText(data)) {
            return DigestUtils.md5DigestAsHex(data.getBytes(StandardCharsets.UTF_8));
        }
        return "";
    }

    /**
     * Hash取模
     */
    public static int hashModulo(String data, int bucket) {
        if (!StringUtils.hasText(data) || bucket <= 0) {
            return 0;
        }
        return Math.abs(data.hashCode()) % bucket;
    }
}

