package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/9 10:02
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class RearEndAppInfoReq extends PageReq {
    @ApiModelProperty("渠道ID")
    private Integer channelId;

    @ApiModelProperty("应用包名")
    private String appBundle;

    @ApiModelProperty("账号状态")
    private Integer isEnable;
}
