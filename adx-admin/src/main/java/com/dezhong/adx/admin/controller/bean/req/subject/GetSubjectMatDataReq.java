package com.dezhong.adx.admin.controller.bean.req.subject;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by szl on 2023/6/7 10:53.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetSubjectMatDataReq extends PageReq {
    @ApiModelProperty("（必填）正常显示：0，按时显示：2，按天显示：1，按月显示：3   注意：时间格式均为yyyyMMddHH")
    private Integer showType;
    @ApiModelProperty("（必填）开始时间 格式 yyyyMMddHH")
    private Integer startTime;
    @ApiModelProperty("（必填）结束时间 格式 yyyyMMddHH")
    private Integer endTime;
    @ApiModelProperty("主体唯一编号")
    private Integer subjectId;
}
