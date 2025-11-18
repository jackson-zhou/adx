package com.dezhong.adx.rtb.util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.net.URLEncoder;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.util.JsonFormat;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 扩展 spring 字符串工具类
 *
 * @author by cjf on 2020/03/22.
 */
@Slf4j
public class StringUtil {
    private static final char[] HEX_CHARS =
            {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final Pattern numPatter = Pattern.compile("^([-+])?\\d+$");


    /**
     * 判断字段是否为空，否默认返回值 ""
     *
     * @param data 数据
     * @return result
     */
    public static String checkNull(String data) {
        if ((StringUtils.hasText(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return "";
        }
        return data;
    }

    /**
     * 生成md5
     *
     * @param data 数据
     * @return MD5
     */
    public static String createMd5(String data) {
        if (StringUtils.hasText(data)) {
            return DigestUtils.md5DigestAsHex(data.getBytes(StandardCharsets.UTF_8));
        }
        return "";
    }

    /**
     * 判断字符串是否为 "" 返回 null
     *
     * @param data 数据
     * @return result
     */
    public static String checkNullRetNull(String data) {
        if (isEmpty(data)) {
            return null;
        }
        return data;
    }

    public static boolean isEmpty(String data) {
        return !StringUtils.hasText(data);
    }

    /**
     * 判断字段是否为空，否默认返回值 ""
     *
     * @param data 数据
     * @return result
     */
    public static String checkNull(Object data) {
        if (ObjectUtil.isEmpty(data)) {
            return "";
        }
        return data.toString();
    }

    /**
     * 判断字段是否为int，否默认返回值 0
     *
     * @param data 数据
     * @return result
     */
    public static int checkInt(String data) {
        if ((ObjectUtil.isNotEmpty(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return 0;
        }
        return Integer.parseInt(data);
    }

    /**
     * 判断字段是否为int，小于0返回0
     *
     * @param data 数据
     * @return result
     */
    public static int checkPositiveNum(String data) {
        int num = checkInt(data);
        if (num < 0) {
            return 0;
        }
        return num;
    }


    /**
     * 判断字段是否为int，小于0返回0
     *
     * @param data 数据
     * @return result
     */
    public static int checkNum(String data) {
        if (StringUtils.hasText(data)) {
            Matcher matcher = numPatter.matcher(data);
            if (matcher.matches()) {
                return Integer.parseInt(data);
            }
        }
        return 0;
    }


    public static Long checkLong(String data) {
        if (StringUtils.hasText(data)) {
            return Long.parseLong(data);
        }
        return null;
    }

    /**
     * 判断字段是否为int，否默认返回值 0
     *
     * @param data 数据
     * @return result
     */
    public static double checkDouble(String data) {
        if ((ObjectUtil.isNotEmpty(data) && "null".equals(data)) || !StringUtils.hasText(data)) {
            return 0;
        }
        return Double.parseDouble(data);
    }


    public static String checkStrLength(String target, int length) {
        if (isEmpty(target)) {
            return "";
        } else if (target.length() > length) {
            return target.substring(0, length);
        }
        return target;
    }


    /**
     * 连接集合字符串
     *
     * @param data      数据
     * @param delimiter 分隔符
     * @return result
     */
    public static String join(List<String> data, String delimiter) {
        if (CollectionUtil.isEmpty(data)) {
            return String.join(delimiter, data);
        }
        return "";
    }

    public static String pdJsonPrint(MessageOrBuilder message) {
        try {
            String json = JsonFormat.printer().preservingProtoFieldNames().print(message);
            if (StringUtils.hasText(json)) {
                json = json.replaceAll("\\n", "");
            }
            return json;
        } catch (InvalidProtocolBufferException e) {
            log.error("pdJsonPrint error:{}", e.getMessage(), e);
        }
        return "";
    }

    public static String pdJsonPrint(String json) {
        if (StringUtils.hasText(json)) {
            json = json.replaceAll("\\n", "");
        }
        return json;
    }

    /**
     * 取模值
     *
     * @param key    值
     * @param bucket 桶数
     * @return 取模结果
     */
    public static int hashModulo(String key, Integer bucket) {
        int val = 0;
        if (StringUtils.hasText(key)) {
            val = (key.hashCode() & Integer.MAX_VALUE) % bucket;
        }
        return val;
    }


    /**
     * BitSet转二进制
     *
     * @param bitSet BitSet
     * @return 二进制
     */
    public static String bitSetToBinary(BitSet bitSet) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < bitSet.length(); i++) {
            if (bitSet.get(i)) {
                stringBuilder.append("1");
            } else {
                stringBuilder.append("0");
            }
        }
        return stringBuilder.toString();
    }

    /**
     * 二进制转BitSet
     *
     * @param binary 二进制
     * @return BitSet
     */
    public static BitSet binaryToBitSet(String binary) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < binary.length(); i++) {
            String c = String.valueOf(binary.charAt(i));
            if ("1".equals(c)) {
                bitSet.set(i, true);
            }
        }
        return bitSet;
    }

    /**
     * 字符串拼接
     *
     * @param delimiter 拼接符
     * @param vals      值
     * @return String
     */
    public static String join(CharSequence delimiter, Object... vals) {
        StringJoiner joiner = new StringJoiner(delimiter);
        Arrays.stream(vals).forEach(val -> joiner.add(val.toString()));
        return joiner.toString();
    }

    /**
     * 字符串拼接 默认 拼接符
     *
     * @param vals 值
     * @return String
     */
    public static String jointKey(Object... vals) {
        if (Objects.isNull(vals)) {
            return null;
        }
        StringJoiner joiner = new StringJoiner("_#_");
        Arrays.stream(vals).forEach(val -> joiner.add(val.toString()));
        return joiner.toString();
    }

    /**
     * 字符串拼接 默认 拼接符
     *
     * @param jointKey 切割字符串
     * @return String
     */
    public static String[] splitKey(String jointKey) {
        return jointKey.split("_#_");
    }


    public static String getErrorInfo(Exception e) {
        Map<String, String> map = new HashMap<>();
        map.put("错误类型", e.getClass().getSimpleName());
        map.put("出错类名", e.getStackTrace()[0].getClassName());
        map.put("出错行号", e.getStackTrace()[0].getLineNumber() + "");
        return map.toString();
    }


    public static char[] encodeHex(byte[] bytes) {
        char[] chars = new char[32];
        for (int i = 0; i < chars.length; i = i + 2) {
            byte b = bytes[i / 2];
            chars[i] = HEX_CHARS[(b >>> 0x4) & 0xf];
            chars[i + 1] = HEX_CHARS[b & 0xf];
        }
        return chars;
    }

    public static String subIsNumber(String valStr, int subLength) {
        if (StringUtils.hasText(valStr)) {
            String number = numPatter.matcher(valStr).matches() ? valStr.trim() : "0";
            return number.length() > subLength ? number.substring(0, subLength) : number;
        }
        return "0";
    }


    /**
     * 判断字符串是否包含中文
     *
     * @param str 字符串
     * @return true 包含
     */
    public static boolean isChinese(String str) {
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= '一' && c <= '龥') {
                return true;
            }
        }
        return false;
    }


    /**
     * 判断字符串是否是数字
     *
     * @param str 字符串
     * @return true 包含
     */
    public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        int length = str.length();
        int index = 0;
        char firstChar = str.charAt(0);

        if (firstChar == '-' || firstChar == '+') {
            if (length == 1) {
                return false; // 单独一个正负号不是数字
            }
            index++;
        }

        boolean hasDot = false; // 标记是否已经出现过小数点
        for (; index < length; index++) {
            char c = str.charAt(index);

            if (c == '.') {
                if (hasDot) {
                    return false; // 多个小数点不合法
                }
                hasDot = true;
                continue;
            }

            if (!Character.isDigit(c)) {
                return false; // 非数字字符不合法
            }
        }
        return true;
    }

    public static String replaceDefault(String val, String macro) {
        if (StringUtils.hasText(val)) {
            return val;
        }
        return macro;
    }

    public static String replaceDefaultEncode(String val, String macro) {
        if (StringUtils.hasText(val)) {
            return URLEncoder.ALL.encode(val, StandardCharsets.UTF_8);
        }
        return macro;
    }


}
