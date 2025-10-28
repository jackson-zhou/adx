package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.util.StringUtils;

/**
 * @author by cjf on 2021/08/09.
 */
@Data
public class SlotDspNameReq {

    @ApiModelProperty(value = "dsp编号")
    private Integer dspId;
    @ApiModelProperty("广告位类型 ")
    private Integer slotTypeId;
    @ApiModelProperty("设备类型 1- Android  2 - ios 3 - 鸿蒙 0 - 其他 ")
    private Integer appType;
    @ApiModelProperty("是否获取广告位状态位开启的数据，默认:true")
    private Boolean slotIsEnable = true;
    @ApiModelProperty("搜索关键字")
    private String searchKey;

    public String getSearchKey() {
        if (StringUtils.hasText(searchKey)) {
            return searchKey.trim();
        }
        return searchKey;
    }
}
