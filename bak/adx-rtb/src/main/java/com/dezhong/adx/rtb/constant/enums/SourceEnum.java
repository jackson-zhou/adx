package com.dezhong.adx.rtb.constant.enums;

/**
 * @author by cjf on 2024/02/29.
 */
public enum SourceEnum {

    YOUDAO(1, "有道");


    private final Integer index;
    private final String desc;


    SourceEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public Integer getIndex() {
        return index;
    }
}
