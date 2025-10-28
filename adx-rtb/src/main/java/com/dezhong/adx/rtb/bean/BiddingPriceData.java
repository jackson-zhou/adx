package com.dezhong.adx.rtb.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author by wenfang.shen on 2022/11/20
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BiddingPriceData {
    /*时间*/
    private Date timeKey;

    /*渠道ID*/
    private Integer channelId;
    /*渠道名称*/
    private String channelName;

    /*广告位ID*/
    private Integer slotId;
    /*渠道广告位名称*/
    private String slotName;

    /*应用ID*/
    private Integer appId;
    /*应用包名*/
    private String appBundle;
    /*应用名称*/
    private String appName;

    /*DSPID*/
    private Integer dspId;
    /*DSP名称*/
    private String dspName;

    /*DSP广告位ID*/
    private Integer dspSlotId;
    /*DSP广告位名称*/
    private String dspSlotName;


    /*关键字*/
    private String keyword;

    private Integer basePrice;
}
