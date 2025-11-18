package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/24 16:18
 */
@Data
public class UpdateModifyImageUrlReq {
    @ApiModelProperty("必须 提供唯一id")
    private Integer reportId;

    @ApiModelProperty("必须 提供图片路径")
    private String imageUrls;
}
