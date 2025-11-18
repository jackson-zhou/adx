package com.dezhong.adx.admin.bean;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2023/1/20
 */
@Data
@Accessors(chain = true)
public class DspUserUnLimitReq {
    private Integer limitDays;
    private String disableEndTime;
    private Long offSetNum;
    private Long pageSize;
}
