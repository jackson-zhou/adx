package com.dezhong.adx.rtb.util;

import java.util.Random;

/**
 * @author by cjf on 2021/08/11.
 */
public class MathUtil {

    public static Integer randomPric(int min, int max) {
        Random random = new Random();
        return random.nextInt(max) % (max - min + 1) + min;
    }

}
