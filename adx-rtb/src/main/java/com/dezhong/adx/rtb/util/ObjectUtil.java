package com.dezhong.adx.rtb.util;

import org.springframework.lang.Nullable;
import org.springframework.util.ObjectUtils;

/**
 * @author by cjf on 2020/03/23.
 */
public class ObjectUtil extends ObjectUtils {

    public static boolean isNotEmpty(@Nullable Object str) {
        return !isEmpty(str);
    }

    public static boolean isNotNullNotZero(Integer target) {
        return target != null && target != 0;
    }

}
