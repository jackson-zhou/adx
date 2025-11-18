package com.dezhong.adx.rtb.constant;

/**
 * 人群标签值，对应二进制下标
 *
 * @author by cjf on 2022/07/31.
 */
public interface TagIndexConstants {
    // @formatter:off
    /** 秒针表示坐标，下标0=1表示请求过，下标1=1表示黑名单 */
    int[] miaoZhengTagIndex = new int[]{0, 1};
    /** 唯品会定向，0 表示没定向，1 表示定向 */
    int WEI_PING_HUI_TAG_INDEX = 0;
    /** 爱奇艺定向，0 表示没定向，1 表示定向 */
    int AI_QI_YI_TAG_INDEX = 1;
    /** 斗鱼定向，0 表示没定向，1 表示定向 */
    int DOU_YU_INDEX = 2;
    // @formatter:on
}
