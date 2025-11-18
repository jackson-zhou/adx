package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.admin.constant.Constants;
import io.jsonwebtoken.lang.Strings;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author by cjf on 2021/08/04.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAdminMatDashboardDetailRes {
    @ApiModelProperty("时间")
    private String time;
    @ApiModelProperty("收入JSON")
    private String incomeJSON;
    @ApiModelProperty("收入")
    private BigDecimal income;
//    @ApiModelProperty(hidden = true)
//    @JSONField(serialize = false)
    @ApiModelProperty("复制金额字段")
    private BigDecimal copy;


    public BigDecimal getIncome() {
        if (Strings.hasText(this.incomeJSON)){
            income = new BigDecimal(this.incomeJSON);
        }
        if (!ObjectUtils.isEmpty(income)) {
            return income.divide(new BigDecimal(Constants.BALANCE_UNIT), 2, RoundingMode.HALF_EVEN);
        }
        return new BigDecimal("0");
    }
}
