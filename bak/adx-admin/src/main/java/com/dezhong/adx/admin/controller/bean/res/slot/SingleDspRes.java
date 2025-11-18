package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/9 17:55
 */
@Data
public class SingleDspRes {
    @ApiModelProperty("dspId")
    private Integer dspId;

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

    @ApiModelProperty("包含预算")
    private String budget;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("请求地址")
    private String bidUrl;

    @ApiModelProperty("价格密钥")
    private String ekey;

    @ApiModelProperty("价格宏")
    private String priceMacro;

    @ApiModelProperty("排序")
    private Integer sort;
}
