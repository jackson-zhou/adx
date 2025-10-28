package com.dezhong.adx.admin.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/11/23.
 */
@Data
public class NotVerifyCreative {
    /** 审核ID */
    private Integer verifyId;
    /** 广告创意ID */
    private Integer creativeId;
    /** adx ID */
    private Integer channelId;
    /** oppo 创意id */
    private Integer oppoCrid;
    /** meiTuMax 创意id */
    private String meiTuMaxCrid;
}
