package com.dezhong.adx.admin.bean;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2023/1/20
 */
@Data
@Accessors(chain = true)
public class DspUserUnLimitByDateTimeReq {
    private String beginTime;
    private String endTime;
    private Long offSetNum;
    private Long pageSize;
    private String tableName;
}
