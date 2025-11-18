package com.dezhong.adx.admin.controller.bean.req.app;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zby  2022/7/19 14:29
 */
@Data
public class IqiyiDataReq {
    @ApiModelProperty("开始时间 yyyy-mm-dd")
    private String startTime;

    @ApiModelProperty("结束时间 yyyy-mm-dd")
    private String endTime;
}
