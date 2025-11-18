package com.dezhong.adx.rtb.manager.tianzao.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/10
 */
@Getter
public enum TianZaoOsEnum {
    ANDROID("Android", "ANDROID"),
    IOS("IOS", "IOS"),
    UNKNOWN("UNKNOWN", "其他"),
    ;
    ;
    private final String index;
    private final String desc;

    TianZaoOsEnum(String index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public static TianZaoOsEnum[] tianZaoOsEnums = TianZaoOsEnum.values();

    public static String find(OsTypeEnum osType){
        TianZaoOsEnum tianZaoOsEnum
                = Arrays.stream(tianZaoOsEnums).filter(osEnum -> osType.toString().equals(osEnum.name())).findAny().orElse(null);
        if (Objects.nonNull(tianZaoOsEnum)){
            return tianZaoOsEnum.toString();
        }
        return null;
    }
}
