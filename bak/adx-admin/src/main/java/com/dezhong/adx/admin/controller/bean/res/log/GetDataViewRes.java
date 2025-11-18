package com.dezhong.adx.admin.controller.bean.res.log;

import com.dezhong.adx.admin.dao.entity.Creative;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.HashMap;
import java.util.List;

/**
 * @author Szl
 * @date 2022/3/30 10:35
 */
@Data
public class GetDataViewRes {
    private Idea creative;
    private String resBody;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("预算编号")
    private Integer dspId;
    @ApiModelProperty("预算名称")
    private String dspName;
    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;
    @ApiModelProperty("渠道广告位名称")
    private String slotName;
    @ApiModelProperty("预算广告位编号")
    private Integer dspSlotId;
    @ApiModelProperty("预算广告位名称")
    private String dspSlotName;
    @Data
    public static class Idea {
        @ApiModelProperty("标题")
        private String title;
        @ApiModelProperty("描述")
        private String textDesc;
        @ApiModelProperty("落地页")
        private String clickUrl;
        @ApiModelProperty("图片 可多个")
        private List<String> imgUrl;
    }
}
