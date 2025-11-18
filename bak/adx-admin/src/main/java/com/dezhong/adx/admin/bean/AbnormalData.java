package com.dezhong.adx.admin.bean;

import lombok.Data;

import java.math.BigInteger;

/**
 * @author by cjf on 2021/12/13.
 */
@Data
public class AbnormalData {

    private String channelName;
    private String slotId;
    private String slotName;
    private BigInteger quantity;
}
