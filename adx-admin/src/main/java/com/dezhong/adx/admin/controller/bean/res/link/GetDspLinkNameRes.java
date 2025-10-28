package com.dezhong.adx.admin.controller.bean.res.link;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2024/04/22.
 */
@Data
public class GetDspLinkNameRes {
    @ApiModelProperty("链接编号")
    private Integer linkId;
    @ApiModelProperty("链接名称")
    private String linkName;
}
