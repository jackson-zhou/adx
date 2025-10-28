package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/10/9 16:29
 */
@Data
public class GetDspInfoRes {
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


    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String budget;

    @ApiModelProperty("包含预算集合")
    private List<GetDspBudget> budgetNameIdList;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("请求地址")
    private String bidUrl;

    @ApiModelProperty("价格密钥")
    private String ekey;

    @ApiModelProperty("价格宏")
    private String priceMacro;

    @ApiModelProperty("DSP 结算方式1：cpm 2: cpd 3:通用")
    private Integer dspType;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("是否启动域名替换 0 不替换，1 替换")
    private Integer replaceDomainStatus;
    @ApiModelProperty("替换主域名功能")
    private String primaryDomainName;
}
