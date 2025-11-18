package com.dezhong.adx.admin.controller.bean.res.link;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2024/04/23.
 */
@Data
public class GetMonitorNameRes {
    @ApiModelProperty("投放链接编号")
    private Integer monitorId;
    @ApiModelProperty("名称")
    private String monitorName;
}
