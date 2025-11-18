package com.dezhong.adx.admin.controller.bean.res.contract;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/08/19 12:28
 */
@Data
public class ContractRes {
    @ApiModelProperty("唯一编号")
    private Integer contractId;

    @JSONField(serialize = false)
    private String contractUrls;

    @ApiModelProperty("文件路径集合")
    private List<String> contractUrl;

    @ApiModelProperty("合同方（1：上游、2：下游）")
    private Integer contractor;

    @ApiModelProperty("合同主体")
    private String contractSubject;

    @ApiModelProperty("合同类型（1:CPM,2:CPD,3:CPA）")
    private String contractType;

    @ApiModelProperty("公司名称")
    private String companyName;

    @ApiModelProperty("签订单位")
    private String nit;

    @ApiModelProperty("备注描述")
    private String describe;

    @ApiModelProperty("有效日期")
    private Integer effectiveDate;

    @ApiModelProperty("截至日期")
    private Integer expirationDate;
}
