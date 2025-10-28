package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/9 16:51
 */
@Data
public class GetDspInfoReq extends PageReq {
    @ApiModelProperty("DSPId")
    private Integer dspId;

}
