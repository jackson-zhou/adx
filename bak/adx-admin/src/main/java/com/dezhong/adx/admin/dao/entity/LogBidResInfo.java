package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * (LogBidResInfo)表实体类
 *
 * @author Szl
 * @since 2022-03-30 09:51:58
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_bid_res_info")
@EqualsAndHashCode(callSuper = true)
public class LogBidResInfo extends Model<LogBidResInfo> {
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
    /** 渠道响应数据 */
    private String resBody;
    /** DSP响应数据 */
    private String dspResBody;

}

