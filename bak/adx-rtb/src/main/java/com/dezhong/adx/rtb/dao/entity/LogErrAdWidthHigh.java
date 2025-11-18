package com.dezhong.adx.rtb.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author by wenfang.shen on 2023/3/16
 */
@Data
@Builder
@TableName("log_err_ad_width_high")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LogErrAdWidthHigh extends Model<LogErrAdWidthHigh> {
    /** 数据对应的竞价请求时间(分钟)*/
    private String timeKeyReq;
    /** 数据对应的上报请求时间(分钟)*/
    private String timeKeyRes;
    /** DSP编号*/
    private Integer dspId;
    /** DSP 广告位编号*/
    private Integer dspSlotId;
    /** Channel编号*/
    private Integer channelId;
    /** 广告位编号*/
    private Integer slotId;
    /** 应用编号*/
    private Integer appId;
    /** 实际⼴告位的宽，单位为像素*/
    private Integer sw;
    /** 实际⼴告位的宽，单位为像素*/
    private Integer sh;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点*/
    private String dx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点*/
    private String dy;
    /** 用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值)*/
    private String ux;
    /** 用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)*/
    private String uy;
    /** 1未替换｜2值超出范围｜3非数字*/
    private Integer errType;
    /** 每次录入总记录*/
    private Integer batchRows;
    /** 批次号分组条件*/
    private Long batchNum;
}
