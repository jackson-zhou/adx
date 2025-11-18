package com.dezhong.adx.admin.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/3/17
 */
@Data
public class LogErrAdWidthHighSlotTotal {
    private Integer slotId;
    private String slotName;
    private Long slotTotal;
    /** 1未替换｜2值超出范围｜3非数字|4浮点数值 */
    private Integer errType;
    private Integer clkSmt;
    private String channelName;
}
