package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import java.util.List;


/**
 * @author 2022-09-13 17:08:54  zyb
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DauInspectionReq extends PageReq {

    @ApiModelProperty(value = "广告位ID集合",required = true, dataType = "String")
    private List<Integer> slotIdList;

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间",required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间",required = true, dataType = "String")
    private String endTime;
}
