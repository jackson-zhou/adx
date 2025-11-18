package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zby  2022/5/31 17:04
 */
@Data
public class WebBaseAreaRes {
    @ApiModelProperty("城市编码")
    private Integer cityCode;
    @ApiModelProperty("城市名称")
    private String cityName;
    @ApiModelProperty("父节点")
    private Integer parentId;
}
