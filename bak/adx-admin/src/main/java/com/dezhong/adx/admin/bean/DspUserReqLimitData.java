package com.dezhong.adx.admin.bean;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author by wenfang.shen on 2023/1/4
 */
@Data
public class DspUserReqLimitData {
    /*用户id*/
    private String userId;
    /*广告位id*/
    private Integer dspId;
    /*DSP广告位id*/
    private Integer dspSlotId;
    /*请求次数*/
    private Integer reqCount;
    /*禁用开始时间*/
    private LocalDateTime disableBeginTime;
    /*禁用结束时间*/
    private LocalDateTime disableEndTime;
    /*创建时间*/
    private String createTime;
}
