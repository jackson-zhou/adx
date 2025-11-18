package com.dezhong.adx.admin.controller.bean.res.slot;

import com.dezhong.adx.admin.controller.bean.res.report.BaseChannelReportRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/06.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetAppReportRes extends BaseChannelReportRes {
    @ApiModelProperty("应用名称")
    private String appName;
    @ApiModelProperty("应用ID")
    private String appId;
}
