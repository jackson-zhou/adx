package com.dezhong.adx.admin.controller.bean.res.slot;

import com.dezhong.adx.admin.controller.bean.res.account.DspNameRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
public class GetOneDauConfigRes {

    @ApiModelProperty("ID")
    private Integer dauId;
    @ApiModelProperty("设置dau名称")
    private String dauName;
    @ApiModelProperty("设dau值")
    private Long dauNum;
    @ApiModelProperty("DSP广告位列表")
    private List<GetOneDauConfigSlotNameRes> dspNameList;
}
