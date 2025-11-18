package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Created by Szl on
 * @date 2021/11/8 16:57
 */
@Data
public class CreativeStatusRes {
    @ApiModelProperty("创意编号")
    private Integer creativeId;

    @ApiModelProperty("计划编号")
    private Integer planId;

    @ApiModelProperty("创意类型")
    private Integer creativeType;

    @ApiModelProperty("创意类型名称")
    private String slotTypeName;

    @ApiModelProperty("图片路径")
    @JSONField(serialize = false)
    private String imgUrl;

    @ApiModelProperty("图片路径集合")
    private List<String> imgUrls;

    @ApiModelProperty("创意预览 视频URL")
    private String videoUrl;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("文本描述")
    private String textDesc;

    @ApiModelProperty("落地页")
    private String landingPage;

    @ApiModelProperty("尺寸（规格）编号")
    private Integer tpid;

    @ApiModelProperty("修改时间")
    private String lastUpdateTime;

    @ApiModelProperty("admin(管理员)审核状态  0-未审核 1-已通过 2-未通过")
    private Integer creativeStatus;

    @ApiModelProperty("admin(管理员)审核描述 审核原因")
    private String creativeDescribe;

    @ApiModelProperty("第三方审核")
    private Integer cert;

    @ApiModelProperty("图片规格")
    private String imgStandard;

    @ApiModelProperty("视频规格")
    private String videoStandard;

    @ApiModelProperty("dsp名称")
    private String dspName;
}
