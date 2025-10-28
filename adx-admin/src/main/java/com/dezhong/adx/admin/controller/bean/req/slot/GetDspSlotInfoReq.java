package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.util.StringUtils;

/**
 * Created by Szl on 2021/10/11 17:36
 *
 * @author Hasee
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetDspSlotInfoReq extends PageReq {
    @ApiModelProperty("可选 提供 dsp广告Code或者广告位名称进行模糊搜索")
    private String searchKey;

    @ApiModelProperty("可选 提供 所属dsp编号")
    private Integer dspId;

    @ApiModelProperty("可选 提供 广告类型 广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频")
    private Integer slotTypeId;

    @ApiModelProperty("可选 提供 dsp合作模式 0-固价，1-分成，2-竞价")
    private Integer settlementType;

    @ApiModelProperty("设备类型 1 Android 2 IOS 3 鸿蒙 4 其他")
    private Integer appType;

    @ApiModelProperty("筛选是否开启 1否 0是")
    private Integer isEnable;

    @ApiModelProperty("标签")
    private String tag;

    @ApiModelProperty("主体Id")
    private String subjectId;

    public String getSearchKey() {
        if (StringUtils.hasText(searchKey)) {
            return searchKey.trim();
        }
        return searchKey;
    }
}
