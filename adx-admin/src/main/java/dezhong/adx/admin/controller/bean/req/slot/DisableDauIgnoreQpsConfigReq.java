package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@Accessors(chain=true)
public class DisableDauIgnoreQpsConfigReq {
    @ApiModelProperty("ID")
    private Integer dauId;

    @ApiModelProperty("是否无视qps配置0是1否")
    private Integer ignoreQpsStatus;
}
