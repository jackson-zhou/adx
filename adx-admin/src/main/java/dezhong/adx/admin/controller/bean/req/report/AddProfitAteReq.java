package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * @author Szl Create on 2022/09/26 11:54
 */
@Data
public class AddProfitAteReq {
    @ApiModelProperty("必须 提供预算编号：dspId")
    private Integer dspId;

    @ApiModelProperty("必须 提供应用包名")
    @NotBlank(message = "appBundle 不能为空")
    private String appBundle;

    @ApiModelProperty("必须 提供关键字")
    @NotBlank(message = "queryWord 不能为空")
    private String queryWord;

    @ApiModelProperty("必须 提供利润率：50（代表50%），100（代表100%）")
    @NotNull(message = "profitRate 不能为空")
    private Integer profitRate;
}
