package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl on 2022/08/07 15:30
 */
@Data
public class GetChannelDataAllShowReq {
    @ApiModelProperty("开始时间 yyyyMMdd")
    private String startTime;
    @ApiModelProperty("结束时间 yyyyMMdd")
    private String endTime;
}
