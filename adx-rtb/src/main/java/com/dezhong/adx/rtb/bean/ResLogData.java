package com.dezhong.adx.rtb.bean;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * (LogBidResInfo)表实体类
 *
 * @author Szl
 * @since 2022-03-29 17:53:07
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResLogData {
    /** 时间 */
    private String timeHour;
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

