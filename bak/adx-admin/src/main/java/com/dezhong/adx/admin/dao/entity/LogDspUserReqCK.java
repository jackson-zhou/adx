package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author by wenfang.shen on 2023/1/4
 */
@Data
@Builder
@TableName("log_dsp_user_req")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LogDspUserReqCK extends Model<LogDspUserReqCK> {
    /*请求时间*/
    private LocalDateTime reqTime;
    /*用户ID*/
    private String userId;
    /*DSPID*/
    private Integer dspId;
    /*DSP广告位ID*/
    private Integer dspSlotId;
    /*DSP名称*/
    private String dspName;
    /*DSP广告位名称*/
    private String dspSlotName;
    /*是否填充0无1有*/
    private Integer isFill;
    /*请求次数*/
    private Integer reqCount;
}
