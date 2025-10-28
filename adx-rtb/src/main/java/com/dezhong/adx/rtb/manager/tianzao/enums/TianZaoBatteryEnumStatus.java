package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

/**
 * 电池充电状态，IOS操作系统必传0 未知 1 不充电 2 充电 3 满电
 */
@Getter
public enum TianZaoBatteryEnumStatus {
    UNKNOWN(0, "未知"),
    NOT_CHARG(1, "不充电"),
    CHARG(2, "充电"),
    CHARG_FULL(3, "满电"),
    ;
    private final Integer index;
    private final String name;

    TianZaoBatteryEnumStatus(Integer index, String name) {
        this.index = index;
        this.name = name;
    }
}
