package com.dezhong.adx.admin.bean;

import lombok.Builder;
import lombok.Data;

/**
 * 用户请求
 * @author by wenfang.shen on 2023/1/4
 */
@Data
@Builder
public class DspUserReqData {
    /*请求时间*/
    private String reqTime;
    /*用户ID*/
    private String userId;
    /*DSPID*/
    private Integer dspId;
    /*DSP广告位ID*/
    private Integer dspSlotId;
    /*是否填充0无1有*/
    private Integer isFill;
    /*请求次数*/
    private Integer reqCount;
}
