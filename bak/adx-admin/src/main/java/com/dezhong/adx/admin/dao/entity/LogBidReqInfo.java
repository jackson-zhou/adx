package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * (LogBidReqInfo)表实体类
 *
 * @author Szl
 * @since 2022-02-22 16:06:45
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_bid_req_info")
@EqualsAndHashCode(callSuper = true)
public class LogBidReqInfo extends Model<LogBidReqInfo> {
    /** 时间 */
    private Integer timeHour;
    /** 渠道编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 广告位编号 */
    private Integer slotId;
    /** DSP广告位编号 */
    private Integer dspSlotId;
    /** 缺少参数原因 */
    private String reason;
    /** 请求数据 */
    private String reqBody;
    /** DSP请求数据 */
    private String dspReqBody;

}

