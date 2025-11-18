package com.adx.rtb.constant;

/**
 * Redis key 常量
 * 迁移自旧代码的 RedisConstants
 */
public interface RedisConstants {
    // 数据统计
    String DATA_REPROT = "r:da:report";
    // 竟得数据统计
    String DATA_REPROT_WIN = "r:da:report:win:";
    // 展示数据统计
    String DATA_REPROT_SHOW = "r:da:report:show:";
    // 点击数据统计
    String DATA_REPROT_CLK = "r:da:report:clk:";
    // 用户展示次数
    String USER_IMP_COUNT = "r:u:ic:";
    // 用户限制开关
    String USER_SWITCH = "r:u:sw:";
    // 重复上报数据统计
    String REPEAT_REPORT = "r:u:rpe:";
    // 广告位请求头数据
    String SLOT_HEADER_DATE = "r:sl:hd:";
}

