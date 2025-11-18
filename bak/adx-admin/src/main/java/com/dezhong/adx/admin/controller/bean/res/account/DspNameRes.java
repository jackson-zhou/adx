package com.dezhong.adx.admin.controller.bean.res.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class DspNameRes implements Serializable {
    private static final long serialVersionUID = 11111L;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;
}
