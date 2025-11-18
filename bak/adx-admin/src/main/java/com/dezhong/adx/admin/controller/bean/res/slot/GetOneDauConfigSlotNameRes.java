package com.dezhong.adx.admin.controller.bean.res.slot;

import com.dezhong.adx.admin.controller.bean.res.account.DspNameRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@Accessors(chain=true)
public class GetOneDauConfigSlotNameRes {

    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;

    @ApiModelProperty("DSP SLOT 集合")
    private List<DspSlotNameRes> dpsSlotNameResList;
}
