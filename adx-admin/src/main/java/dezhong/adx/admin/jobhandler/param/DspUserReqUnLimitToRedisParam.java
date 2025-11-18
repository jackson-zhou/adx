package com.dezhong.adx.admin.jobhandler.param;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/1/20
 */
@Data
public class DspUserReqUnLimitToRedisParam {
    /*限制天数*/
    private Integer limitDays;
    /*每页大小*/
    private Long pageSize;
}
