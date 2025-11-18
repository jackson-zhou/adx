package com.dezhong.adx.admin.controller.bean.req.app;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author Szl
 * @date 2021/11/30 12:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ExteAppMaterialReq extends PageReq {
    @ApiModelProperty("可选 提供 应用编号")
    private Integer appId;
}
