package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

@Getter
public enum TianZaoCodeEnum {
    SUCCESS(0,"成功，正常"),
    FAIL(13,"广告请求失败"),
    ;
    private final Integer code;
    private final String message;

    TianZaoCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
