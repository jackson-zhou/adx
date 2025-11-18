package com.dezhong.adx.admin.jobhandler.param;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/1/8
 */
@Data
public class DspUserReqLimitParam {

    /*请求限制次数*/
    private Integer limitCount;

    /*填充标记 0无填充1有填充*/
    private Integer fillFlag;

    /*限制天数*/
    private Integer limitDays;

    /*每页大小*/
    private Long pageSize;
}
