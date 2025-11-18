package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/4/22 12:36
 */
@Data
public class ModifyRemarkReq {
    @ApiModelProperty("必须 提供唯一id")
    private Integer reportId;

    @ApiModelProperty("备注")
    private String remark;
}
