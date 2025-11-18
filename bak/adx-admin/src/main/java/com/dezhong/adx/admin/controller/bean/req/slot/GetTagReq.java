package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * Created by Szl on 2021/10/11 17:36
 * @author Hasee
 */

@Data
public class GetTagReq {


    @ApiModelProperty("DSP编号")
    private Integer dspId;


    @ApiModelProperty("DSP广告位编号")
    private String dspSlotIds;
}
