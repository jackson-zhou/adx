package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * (ErrWarningInfo)表实体类
 *
 * @author cjf
 * @since 2023-05-21 14:22:31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_err_warning_info")
@EqualsAndHashCode(callSuper = true)
public class ErrWarningInfo extends Model<ErrWarningInfo> {
    /** 数据对应的竞价请求时间(小时) */
    private Integer timeKey;
    /** Channel编号 */
    private Integer channelId;
    /** 广告位编号 */
    private Integer slotId;
    /** DSP编号 */
    private Integer dspId;
    /** DSP 广告位编号 */
    private Integer dspSlotId;
    /** 应用编号 */
    private Integer appId;
    /** 事件行为，对应rtb#EventTypeEnum */
    private String eventType;
    /** 源数据 */
    private String data;
    /** 错误数据 */
    private String errData;
    /** 1 ua异常 */
    private Integer errType;

}

