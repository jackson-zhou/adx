package com.dezhong.adx.admin.controller.bean.req.app;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zby  2022/7/19 14:29
 */
@Data
public class UseStateReq{
    @ApiModelProperty("应用包唯一id")
    private Integer apkId;
}
