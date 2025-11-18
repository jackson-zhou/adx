package com.dezhong.adx.admin.controller.bean.req.subject;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author by szl on 2023/7/25 16:19.
 */
@Data
public class UpdateDspSubjectFormerNameReq {
    @ApiModelProperty("唯一id")
    private Integer reportId;
    @ApiModelProperty("广告主主体曾用名")
    private String formerName;
}
