package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

@Getter
public enum TianZaoSourceTypeEnum {
    APP("app"),WAP("wap");
    private final String value;

    TianZaoSourceTypeEnum(String value) {
        this.value = value;
    }
}
