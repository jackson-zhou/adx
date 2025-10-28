package com.dezhong.adx.rtb.manager.fengfei.res.bean;

import lombok.Data;

/**
 * @author by szl on 2022/11/21 15:36.
 */
@Data
public class FengFeiBidDealRes {
    /**
     * 竞价类型（目前只支持 RTB）
     * 1.rtb;
     */
    private Integer type;
    /**
     *每千次曝光出价，单位：人民币分
     * 注：RTB 交易必填
     */
    private Integer price;
    /**
     *胜出通知
     * 注：RTB 交易必填
     */
    private String nurl;
}
