package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

/*	Required	是否允许获取 IDFA，IOS 操作系统必传 0:未确定，开发者尚未请求用户许可;
    1:受限制，用户可以退出 IDFA 在设备级别的所有应用程序;
    2:被拒绝，用户选择退出IDFA;
    3:授权，可以继续获取IDFA */
@Getter
public enum TianZaolmtEnum {
    RESTRICTED(1,"受限制"),
    REJECTED(2,"被拒绝"),
    AUTHORIZATION(3,"授权"),
    ;
    private final Integer index;
    private final String name;

    TianZaolmtEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }
}