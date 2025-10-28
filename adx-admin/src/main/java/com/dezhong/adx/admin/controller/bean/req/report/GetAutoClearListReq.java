package com.dezhong.adx.admin.controller.bean.req.report;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zby 2022年6月23日
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetAutoClearListReq extends PageReq {
    @ApiModelProperty("时间")
    private String reportDate;
    @ApiModelProperty("DSP ID")
    private Integer dspId;
    @ApiModelProperty("DSP 广告位ID")
    private Integer dspSlotId;
}
