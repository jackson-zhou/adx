package com.dezhong.adx.admin.constant.enums.error;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 错误异常定义
 *
 * @author by cjf on 2021/4/18.
 */
@Getter
@AllArgsConstructor
public enum SystemErrorEnum implements ErrorCode {

    // 200-299：格式与参数错误
    LACK_PARAM(201, "缺乏必要的参数"),
    PARAM_TYPE(202, "参数格式错误"),
    JSON_FORMAT(203, "JSON数据格式错误"),
    CONTENT_TYPE_TYPE(204, "Content-Type 格式错误,请查看 API 对应类型"),

    /*---------------------------------ADMIN.系统服务器异常信息--------------------------------*/
    FAIL(400, "请求失败"),
    UNAUTHORIZED(401, "未认证（用户未登录）"),
    NOT_FOUND(404, "接口不存在"),
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),

    /*---------------------------------1.常见操作异常信息---------------------------------*/
    ILLEGAL_TOKEN(1001, "非法的token"),
    ILLEGAL_USER(1002, "账户或者密码错误"),
    OBJECT_COPY(1003, "对象转换异常"),
    FILE_UPLOAD_ERROR(1004, "文件上传异常"),
    ACCOUNT_IS_REPEAT(1005, "此用户名已存在"),
    OBTAIN_APP_NO(1006, "爬取不到应用信息,请重试"),
    OBTAIN_APP_ERROR(1007, "爬取应用信息异常"),


    /*---------------------------------2.用户模块异常信息 2000 - 2999 --------------------------------*/
    LOGIN_ERROR(2000, "登录异常"),
    /*---------------------------------3.广告模块异常信息 3000 - 3999 --------------------------------*/
    MATCH_SET_FLOW(3000, "配置广告流量异常，数据可能存在！"),
    SLOT_MANAGE(3001, "查询配置广告列表异常"),
    SLOT_ONE_MANAGE(3002, "查询单条配置广告异常"),
    SLOT_FLOW_TOP(3003, "置顶广告配置异常"),
    DELETE_SLOT_FLOW_INFO(3004, "修改广告配置状态异常"),
    UPDATE_MATCH_SET_FLOW(3005,"修改广告配置异常"),
    GET_ALL_SLOT_FLOW(3006,"流量耗尽邮件提醒异常"),
    DURATION_OF_FLOW(3007,"流量配置即将过期邮件提醒异常"),
    DOWN_BATCH_TEMPLATE(3008, "下载批量导入流浪模板异常"),
    HEADER_EARLY_WARNING(3009, "header头预警异常"),
    DATA_IMPORT(3010,"数据导入异常"),
    SLOT_FLOW_MAP_SLOT_ID(3011, "适配id已经存在。"),
    ADD_SLOT_FLOW(3012, "添加流量配置异常。"),
    DAU_LACK_DSP_SLOT(3013,"更新DAU配置异常，缺少dsp广告位配置"),
    ADD_LACK_DSP_SLOT(3014,"添加DAU配置异常，缺少配置信息"),
    ADD_CHANNEL_MONITOR(3015,"添加监测链接信息异常"),
    UPDATE_CHANNEL_MONITOR(3016,"更新监测链接信息异常"),
    /*---------------------------------4.结算管理异常信息 4000 - 4999 --------------------------------*/
    GET_MAT_LIST(4000, "获取Mat覆盖数据异常"),
    GET_DIST_LIST(4001, "获取取Dist覆盖数据异常"),
    GET_LEDGER_LIST(4002, "获取结算数据管理列表异常"),
    DEDUCTION_LEDGER(4003, "扣量比例异常"),
    IS_SHOW_LEDGER(4004, "控制广告是否展示异常"),
    DOWN_LEDGER_LIST(4005, "下载Ledger报表异常"),
    IMPORT_LEDGER_REPORT_DATA(4006, "手动导入数据异常"),
    /*---------------------------------5.明细管理异常信息 5000 - 5999 --------------------------------*/
    DOWN_DETAIL_LIST(5000, "下载Detail明细报表异常"),
    GET_DETAIL_LIST(5001, "查询Detail明细报表异常"),
    IS_RIGHT(5002, "结算数据模块异常，可能包含了某些已经被展示的数据！"),
    REMARK(5002, "结算数据备注模块异常"),
    BUCKLE(5003 , "明细报表扣量异常"),
    IMPORT_DATE_ERROR(5004 , "修改数据已展示"),
    IMPORT_BILLING_DATA_EXCEPTION(5005 , "导入结算数据异常"),
    DATA_VERIFICATION_FAILED(5006 , "修改数据校验不通过"),
    LIST_THE_AGGREGATION_DETAIL(5007 , "统计上个月的结算数据明细异常"),
    /*---------------------------------6.月度结算表总汇异常信息 6000 - 6999 --------------------------------*/
    GET_CONFLUENCE_LIST(6000, "获取汇总报表异常"),
    SYNCHRONIZE(6001, "同步Confluence表格异常"),
    DOWN_DETAIL_CF_LIST(6002, "下载明细汇总异常"),
    DOWN_DETAIL_MEDIA_LIST(6003, "下载明细异常（媒体）"),
    UPDATE_ACCOUNT(6004, "更改结算状态异常"),
    UPDATE_MODIFY_THE_DISPLAY(6005, "更改汇总展示状态异常"),
    DOWN_REPORT_COLLECT_LIST(6006, "下载汇总报表异常"),
    GET_MEDIA_REPORT_COLLECT_LIST(6007,"媒体段查询汇总异常"),
    ADD_BILL_FILE(6008, "上传发票"),
    DOWN_DETAIL_REPORT(6009, "下载明细报表异常"),
    MODIFY_UPDATE_IMAGE_URL(6010, "修改媒体端图片路径异常"),
    MODIFY_UPDATE_ODD(6011,"修改快递单号异常"),
    MODIFY_REMARK(6012, "修改备注异常"),
    DOWN_SUBJECT_COLLECT_XLSX(6013, "下载主体报表异常"),
    /*---------------------------------7.媒体结算管理 7000 - 7999 --------------------------------*/
    GET_MEDIA_RECONCILIATION_LIST(7000, "获取媒体对账单异常"),
    UPLOAD_BILL_FILE(7001, "添加票据路径异常"),
    IS_STATE(7002, "更改开票状态异常"),
    /*---------------------------------8.拉活管理-广告计划 8000 - 8999 --------------------------------*/
    ADD_SLOT_PLAN(8000,"添加广告计划异常"),
    GET_BRAND_MODEL_LIST(8001,"获取设备机型异常"),
    GET_SLOT_PLAN_LIST(8002,"获取广告计划列表异常"),
    GET_ONE_SLOT_PLAN(8003,"获取单条广告计划数据异常"),
    DOWN_SLOT_PLAN_LIST(8004,"下载广告计划列表异常"),
    UPDATE_ONE_SLOT_PLAN(8005,"修改广告计划异常"),
    GET_PLAN_NAME_ID(8005,"获取广告计划名称与编号异常"),
    UPDATE_PLAN_STATE(8006,"修改广告计划状态异常"),
    /*---------------------------------8.拉活管理-广告创意 9000 - 9999 --------------------------------*/
    ADD_CREATIVE(9000,"添加广告创意异常"),
    GET_CREATIVE_LIST(9001,"获取广告创意列表异常"),
    GET_IDEA_LIST(9001,"获取广告创意列表异常"),
    GET_IDEA_ONE(9001,"获取广告创意异常"),
    DOWN_SLOT_CREATIVE_LIST(9002,"下载广告创意报表异常"),
    GET_ONE_CREATIVE(9003,"获取单条广告创意信息异常"),
    REVISE_CREATIVE(9004,"根据创意编号修改数据异常"),
    REVISE_CREATIVE_STATE(9005,"修改创意广告的状态异常"),
    ADD_VERIFY_INFO(9006,"添加媒体对创意审核信息异常"),
    CREATIVE_STATUS_LIST(9007,"获取创意审核列表异常"),
    REVISE_VERIFY_INFO(9008,"修改媒体对创意审核信息异常"),
    REVISE_CREATIVE_REVIEW(9009,"修改管理员的审核状态"),
    REVISE_IDEA_REVIEW(9010,"修改创意异常"),
    DOWN_IDEA_REVIEW(9011,"下载创意异常"),
    GET_SLOT_VERFY_STATUS_LIST(9010, "获取媒体审核创意列表异常"),
    /*---------------------------------9.查询应用列表信息 10000 - 10099 --------------------------------*/
    APP_INFO_PAGE(10000 , "获取应用信息列表异常"),
    /*---------------------------------9.查询应用列表信息 10100 - 10199 --------------------------------*/
    ON_THE_ORDER(10100, "热度自增Id异常"),
    /*---------------------------------10.请求响应日记 10200 - 10299 --------------------------------*/
    GET_LOGBID_REQ_LIST(10200, "下载请求日记异常"),
    GET_LOGBID_RES_LIST(10200, "下载响应日记异常"),
    DELETE_LOG_BID_REQ_INFO(10201, "清除 LogBidReqInfo 异常"),
    DELETE_LOG_BID_RES_INFO(10202, "清除 LogBidResInfo 异常"),
    /*---------------------------------11.渠道管理模块异常 10300 - 10399 --------------------------------*/
    DOWN_DSP_REPORT(10300, "DSP报表下载异常"),
    /*---------------------------------11.秒针提醒和查询模块异常 10400 - 10499 --------------------------------*/
    SECOND_HAND_REMINDER(10400, "秒针过滤比例提醒异常"),
    GROUP_SECONDHAND(10401, "秒针数据聚合异常"),
    SECOND_HANDENTRY(10402, "录入redis秒针数据异常"),
    GET_REPORT_SECONDHAND(10403, "查询秒针数据报表异常"),
    /*---------------------------------12.合同提醒和查询模块异常 10500 - 10599 --------------------------------*/
    EXPIRATION_WARNING(10500, "合同到期提醒异常"),
    SET_LOW_PRICE(200000, "数据类型错误"),

    /*---------------------------------13.穿山甲模块异常  10600 - 1650 --------------------------------*/
    INTERFACE_CALL_EXCEPTION(10600, "参数错误"),

    JSON_PROCESSING_EXCEPTION(10601, "参数解析异常"),

    PRODUCT_DOES_NOT_EXIST(10602, "商品不存在"),


    LIVE_DOES_NOT_EXIST(10602, "直播间不存在"),
    GET_LIVE_LIST(10603,"获取获取直播管理列表异常"),
    MIN_PRICE_GREATER_THAN_MAX_PRICE(10604,"最小价格不能大于最大价格"),
    MIN_COS_RATIO_GREATER_THAN_MAX_COS_RATIO(10605,"最小分佣不能大于最大分佣"),
    MIN_SELL_NUM_GREATER_THAN_MAX_SELL_NUM(10606,"最小售卖数大于不能大于最大售卖数"),
    /*---------------------------------14.渠道查询模块异常  10700 - 10799 --------------------------------*/
    GET_CHANNEL_REPORT_LIST(10700, "渠道查询条件不得跨年"),
    DOWN_CHANNEL_REPORT_LIST(10701, "下载渠道查询条件不得跨年"),
    GET_DSP_REPORT_LIST(10702, "预算查询条件不得跨年"),
    DOWN_DSP_REPORT_LIST(10703, "下载预算查询条件不得跨年"),
    GET_TIME_REPORT(10704, "查询时段报表不得跨年"),
    DOWN_TIME_REPORT(10705, "下载时段报表不得跨年"),
    GET_DS_LIST(10706, "获取预算详细数据不得跨年"),
    GET_SUBJECTMAT_DATA(10707, "获取广告主数据不得跨年"),
    DOWN_SUBJECTMA_TDATA(10708, "下载广告主数据不得跨年")
    ;


    private final Integer code;

    private final String message;

}
