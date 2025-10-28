package com.dezhong.adx.admin.jobhandler.param;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/2/11
 */
@Data
public class DspUserReqUnLimitToRedisByCondParam {
    private String beginTime;
    private String endTime;
    private Long pageSize;
    private String tableName;
}
