package com.dezhong.adx.admin.controller.bean.res.subject;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class GetSubjectNameRes {
    @ApiModelProperty("主题唯一编号")
    private Integer subjectId;
    @ApiModelProperty("主题名称")
    private String subjectName;
}
