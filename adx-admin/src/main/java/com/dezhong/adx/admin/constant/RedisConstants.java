package com.dezhong.adx.admin.constant;

/**
 * Redis key
 * <p> key 命名规范：系统名：业务模块：业务含义
 * <p> 缩写简称，减少 redis 内存消耗
 * ==================================
 * <p> adm：admin
 * <p> u: user
 * <p> da: data
 * <p> sl: slot
 * <p> cr: creative
 * ==================================
 *
 * @author by cjf on 2021/4/5.
 */
public interface RedisConstants {

    // 登录用户 redis key
    String LOGIN_TOKEN_KEY = "adm:u:login_tokens:";
    // cpm 监控收件人
    String CPM_MAILBOX = "adm:monitor:mailbox";
    // 渠道下滑预警收件人
    String DEV_MAILBOX = "adm:monitor:maiboxdebug";
    // 竞价系统服务ip
    String ROUTE_ADDRESS = "adm:cig:route";
    // 预警 UA
    String WARNING_UA = "adm:warning:ua:";
    // 预警 宏
    String WARNING_MACRO = "adm:warning:macro:";
    // 更新 rtb jvm 内存数据
    String DATA_UPDATE = "r:da:update";
    // HASH 添加创意去审核
    String CREATIVE_PUSH = "r:cr:push";
    // 用户黑名单
    String USER_BLACK = "r:u:b:";
    // HASH 用户IP黑名单
    String USER_BLACK_IP = "r:u:b:ip:";
    // 滴滴包名定向
    String USER_ORIEN_DIDI = "r:u:o:d:";
    // HASH 需要爬取的包
    String CRAWL_DATA = "r:da:craul";
    // HASH 爬取到的应用信息
    String CRAWL_APP_INFO = "r:da:craul:info";
    // 带 header 头的广告编号添加 Redis
    String SLOT_HEADER_DATE = "r:da:header";
    // 带 header 头的广告 关停对应 dspId
    String PAUSE_PACKAGE_NAMES = "r:da:pausePackageNames";
    // 带 header 头的编号是否重复提醒
    String SLOT_HEADER_REPEAT = "r:da:repeatData";
    // 请求日志 数据来源 ADX-RTB 项目
    String DATA_REQUEST_INFO = "r:da:req:info";
    // 响应日志 数据来源 ADX-RTB 项目
    String DATA_REQUEST_MATERIAL = "r:da:req:material";
    // 秒针过滤比例统计 key：channel_id + _ + slot_id
    String SECOND_HAND_RATIO = "r:da:sh";
    // 秒针非过滤比例统计 key：channel_id + _ + slot_id
    String SECOND_HAND_RATIO_NO = "r:da:shNo";
    // 秒针过滤调用接口实际数量 key：channel_id + _ + slot_id + dsp_id + _ + dsp_slot_id
    String SECOND_HAND_INTERFACE_CALL_NUMBER = "r:da:shicn";
    // 是否秒针预警重复
    String SECOND_HAND_WARNING_REPEAT = "r:da:shwr";
    // 应用审核状态通知
    String APP_REVIEW_STATUS = "dist:app:review:status";

    // ADX竞价的 IP和端口 (用来模拟请求的)
    String REQUEST_GENERATOR_PATH = "REQUEST_GENERATOR_PATH";


    // 统计总DAU数量
    String DAU_TOTAL = "r:dau:total:";

    // 统计渠道广告位请求数量
    String DAU_SLOT_TOTAL = "r:{dauslot}:total:";

    // 统计dsp广告位请求数量
    String DAU_DSP_SLOT_TOTAL = "r:{daudspslot}:total:";

    // 检查 dau 结果
    String DAU_DSP_SLOT_MEGER = "r:{daudspslot}:meger";
    String DAU_SLOT_MEGER = "r:{dauslot}:meger";

    // DSP 用户新增时间
    String DSP_USER_ADD_TIME = "DSP_USER_LIMIT_ADD_TIME";

    // DSP 用户删除时间
    String DSP_USER_DEL_TIME = "DSP_USER_LIMIT_DEL_TIME";

    // DSP 请求用户
    String DSP_USER = "r:s:u:";

    // 广告宽高宏替换异常告警比例
    String LOG_WH_ERR_PERCENT = "LOG_WH_ERR_PERCENT";
    // 数据刷新
    String DATA_REFRESH = "r:da:refresh";

}
