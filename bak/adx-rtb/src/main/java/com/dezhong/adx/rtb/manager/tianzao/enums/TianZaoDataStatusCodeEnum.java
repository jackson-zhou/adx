package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

@Getter
public enum TianZaoDataStatusCodeEnum {
        SUCCESS(200,"成功，正常"),
        NO_DATA(1,"暂无数据"),
        PROCESS_FAIL(2,"广告处理失败"),
        PARAM_LACK(3,"缺少必要参数"),
        PARAM_CONVER(4,"参数转换错误"),
        ILLEGAL_INPUT(5,"非法输入"),
        PHONE_FORMAT (7,"手机号格式不正确"),
        ILLEGAL_REQUEST(403,"请求不合法"),
        ILLEGAL_IP(405,"IP 不合法"),
        SYSTEM_EXCEPTION(500,"系统内部异常"),
    ;
    private final Integer code;
    private final String message;

    TianZaoDataStatusCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
