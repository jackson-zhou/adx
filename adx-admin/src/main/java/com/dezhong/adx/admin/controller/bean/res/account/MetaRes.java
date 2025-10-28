package com.dezhong.adx.admin.controller.bean.res.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/07/15.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetaRes {
    @ApiModelProperty("设置该路由在侧边栏和面包屑中展示的名字")
    private String title;
    @ApiModelProperty("设置该路由的图标")
    private String icon;
    @ApiModelProperty("设置为true，则不会被 <keep-alive>缓存")
    private boolean noCache;
}
