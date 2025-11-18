package com.dezhong.adx.rtb.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 记录请求参数实体
 *
 * @author by cjf on 2022/02/26.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReqLogData {

    /** 时间 */
    private String timeHour;
    /** 渠道编号 */
    private Integer channelId;
    /** DSP编号' */
    private Integer dspId;
    /** 广告位编号 */
    private Integer slotId;
    /** DSP广告位编号 */
    private Integer dspSlotId;
    /** 原因 */
    private String reason;
    /** 请求数据 */
    private String reqBody;
    /** DSP请求数据 */
    private String dspReqBody;
}
