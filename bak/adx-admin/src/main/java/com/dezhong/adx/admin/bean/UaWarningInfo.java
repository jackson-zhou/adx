package com.dezhong.adx.admin.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

/**
 * @author by cjf on 2023/05/21.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UaWarningInfo {

    private String channelName;
    private String slotId;
    private String slotName;
    private BigInteger quantity;
}
