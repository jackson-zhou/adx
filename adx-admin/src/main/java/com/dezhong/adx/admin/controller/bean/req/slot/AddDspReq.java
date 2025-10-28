package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/9 15:33
 */
@Data
public class AddDspReq {
    @ApiModelProperty("QPS阀值")
    private Integer dspThreshold;

    @ApiModelProperty("公司名称")
    private String companyName;

    @ApiModelProperty("简称")
    private String dspName;

    @ApiModelProperty("联系人")
    private String contactPerson;

    @ApiModelProperty("联系电话")
    private String contactPhone;

    @ApiModelProperty("联系邮箱")
    private String contactEmail;

    @ApiModelProperty("包含预算编号如果多个请用逗号隔开：1,2,3,")
    private String budget;

    @ApiModelProperty("请求地址")
    private String bidUrl;

    @ApiModelProperty("价格密钥")
    private String ekey;

    @ApiModelProperty("价格宏")
    private String priceMacro;

    @ApiModelProperty("DSP类型 1：cpm 2: cpd 3:通用")
    private Integer dspType;

    @ApiModelProperty("请输入要排序的位置：1，2，3，4，5，6，7  1为最前7为最小")
    private Integer sort;
}
