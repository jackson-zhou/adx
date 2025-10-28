package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Szl
 * @date 2022/3/17 15:39
 */
@Data
public class GetReportCollectListRes {
    @ApiModelProperty("唯一编号")
    private Integer reportId;
    @ApiModelProperty("创建日期")
    private Integer dateCreated;
    @ApiModelProperty("日期时间")
    private Integer reportDate;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道主体名")
    private String subjectName;
    @ApiModelProperty("结算方式(1:CPM,2:CPD,3:CPA)")
    private Integer settleWay;
    @ApiModelProperty("已结算展示")
    private Integer alreadyShowSmt;
    @ApiModelProperty("已结算点击")
    private Integer alreadyClkSmt;
    @ApiModelProperty("已结算支出")
    private BigDecimal alreadyExpenses;
    @ApiModelProperty("待结展示量")
    private Integer awaitShowSmt;
    @ApiModelProperty("待结点击量")
    private Integer awaitClkSmt;
    @ApiModelProperty("待结支出")
    private BigDecimal awaitExpenses;

    @JSONField(serialize = false)
    private String ticketUrl;

    @ApiModelProperty("票据的路径")
    private List<String> ticketUrls;

    @ApiModelProperty("是否展示（0-已展示，1-未展示）")
    private Integer isShow;
    @ApiModelProperty("快递单号")
    private String odd;
    @ApiModelProperty("是否结算（0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现）")
    private Integer isAccount;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("下载明细ID")
    private String detailId;
    @ApiModelProperty("最后操作者")
    private String setShowName;
    @ApiModelProperty("最后操作时间")
    private String setShowTime;
}
