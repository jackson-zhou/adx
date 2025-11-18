package com.dezhong.adx.admin.controller.bean.req.link;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2024/04/23.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetMonitorInfoReq extends PageReq {
    @ApiModelProperty("监测编号")
    private Integer monitorId;
    @ApiModelProperty("渠道编号")
    private Integer channelId;

}
