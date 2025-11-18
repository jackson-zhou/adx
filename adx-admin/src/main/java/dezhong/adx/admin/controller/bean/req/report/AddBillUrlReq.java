package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/28 15:20
 */
@Data
public class AddBillUrlReq {
    @ApiModelProperty("提供图片路径多张请用逗号隔开如：Url1.jpg,Url2.jpg,Url3.jpg")
    private String fileUrl;

    @ApiModelProperty("提供给予的路径 编号")
    private Integer reportId;
}
