package com.dezhong.adx.admin.constant.enums;

import lombok.Getter;

/**
 * @author by cjf on 2021/01/18.
 */
@Getter
public enum CrawlAppEnum {

    HUAWEI(1, "华为"),
    XIAOMI(2, "小米"),
    VIVO(3, "VIVO"),
    MEIZU(4, "魅族"),
    YingYongBao(5, "应用宝"),
    BAIDU(6, "百度"),
    _360(7, "360"),
    KUAN(8, "酷安"),
    ;

    private final Integer index;
    private final String desc;

    CrawlAppEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }


    public static CrawlAppEnum match(Integer index) {
        for (CrawlAppEnum value : CrawlAppEnum.values()) {
            if (value.getIndex().equals(index)) {
                return value;
            }
        }
        return null;
    }

}
