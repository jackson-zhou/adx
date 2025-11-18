package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/05.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetChannelSlotReq extends PageReq {

    @ApiModelProperty("广告位类型编号")
    private Integer slotTypeId;
    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("搜索，应用包名")
    private String appBundle;
    @ApiModelProperty("搜索，广告名")
    private String searchKey;
    @ApiModelProperty("搜索：状态")
    private Integer isEnable;
    @ApiModelProperty("搜索：应用名称")
    private String appName;
}
