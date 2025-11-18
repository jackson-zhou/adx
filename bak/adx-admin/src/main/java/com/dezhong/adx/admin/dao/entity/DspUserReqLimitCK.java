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
@TableName("dsp_user_req_limit")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DspUserReqLimitCK extends Model<DspUserReqLimitCK> {
    /*用户ID*/
    private String userId;
    /*DSPID*/
    private Integer dspId;
    /*DSP广告位id*/
    private Integer dspSlotId;
    /*禁用开始时间*/
    private LocalDateTime disableBeginTime;
    /*禁用结束时间*/
    private LocalDateTime disableEndTime;
}
