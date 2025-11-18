package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Szl
 * @date 2022/3/21 12:20
 */
@Data
public class DownMediaReportCollectListReq{
    @NotBlank(message = "唯一id不能为空")
    @ApiModelProperty(value = "唯一id 如：123",required = true, dataType = "Integer")
    private Integer reportId;

    @ApiModelProperty("渠道编号。用于后台下载时提供")
    private Integer channelId;
}
