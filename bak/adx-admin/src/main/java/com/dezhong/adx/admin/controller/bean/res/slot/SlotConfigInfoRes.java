package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SlotConfigInfoRes {
    @ApiModelProperty("dsp广告位id")
    private Integer dspSlotId;
    @ApiModelProperty("dsp广告位名称")
    private String dspSlotName;
    @ApiModelProperty("dsp 编号")
    private Integer dspId;
    @ApiModelProperty("dsp 名称")
    private String dspName;
    @ApiModelProperty("流量值")
    private Integer flowSize;
    @ApiModelProperty("是否匀速投放 0-否，1-是")
    private Integer isEvenly;
    @ApiModelProperty("投放时间(\\r\\n比如定向到周日的16点，17点，29点投放，在周二的8点，9点，10点投放，在MySQL里记录为 “0|(16|17|20)|2(08|09|10)”）,全部用0替代)")
    private String putTime;
    @ApiModelProperty("开始投放时间 yyyy-MM-dd")
    private String startTime;
    @ApiModelProperty("结束投放时间 yyyy-MM-dd")
    private String endTime;
}
