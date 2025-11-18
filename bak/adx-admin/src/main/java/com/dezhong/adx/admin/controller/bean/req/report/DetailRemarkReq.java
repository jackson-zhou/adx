package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/21 18:01
 */
@Data
public class DetailRemarkReq {
    @ApiModelProperty("提供 report_id")
    private Integer reportId;

    @ApiModelProperty("备注内容")
    private String remark;
}
