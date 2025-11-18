package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2021/08/09.
 */
@Data
public class GetAppNameRes {
    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("应用名称")
    private String appName;
}
