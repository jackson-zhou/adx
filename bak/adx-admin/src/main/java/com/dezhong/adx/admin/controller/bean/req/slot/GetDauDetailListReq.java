package com.dezhong.adx.admin.controller.bean.req.slot;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain=true)
public class GetDauDetailListReq extends PageReq {

    @ApiModelProperty("dauId")
    private Integer dauId;

    @ApiModelProperty("查询的天 yyyyMMdd")
    private String startTime;

    @ApiModelProperty("查询的天 yyyyMMdd")
    private String endTime;

}
