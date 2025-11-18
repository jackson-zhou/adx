package com.dezhong.adx.admin.controller.bean.res.app;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2021/12/8 21:43
 */
@Data
public class GetAppNameAndIdReq {
    @ApiModelProperty("应用名称")
    private String appName;

    @ApiModelProperty("应用编号")
    private Integer appId;
}
