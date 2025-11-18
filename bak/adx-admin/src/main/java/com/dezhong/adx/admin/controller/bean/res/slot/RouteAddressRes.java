package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/05/09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouteAddressRes {

    @ApiModelProperty("名称")
    private String name;
    @ApiModelProperty("ip 地址")
    private String ip;
}
