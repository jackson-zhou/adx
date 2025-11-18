package com.dezhong.adx.admin.controller.bean.res.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.annotation.CsvFieldMeta;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class GetMediaReportCollectRes {
    @ApiModelProperty("列表数据")
    private Page<GetMediaReportCollectListRes> getMediaReportCollectListRes;
    @ApiModelProperty("true 表示已经结算完毕  false 表示未结算完毕")
    private Boolean isComplete;
    @ApiModelProperty("总条数")
    private long total;
}
