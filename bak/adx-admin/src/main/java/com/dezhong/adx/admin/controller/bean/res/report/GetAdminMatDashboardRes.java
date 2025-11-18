package com.dezhong.adx.admin.controller.bean.res.report;

import com.dezhong.adx.admin.constant.Constants;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * @author by szl on 2022/02/10.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAdminMatDashboardRes {
    @ApiModelProperty("昨日收入 (元)")
    private BigDecimal yesterIncome;
    @ApiModelProperty("近七日收入（元）")
    private BigDecimal weeklyIncome;
    @ApiModelProperty("近30天收入（元）")
    private BigDecimal monthlyIncome;
    @ApiModelProperty("累计总收入（元）")
    private BigDecimal totalIncome;
    @ApiModelProperty("明细")
    private List<GetAdminMatDashboardDetailRes> detail;


    public BigDecimal getYesterIncome() {
        if (!ObjectUtils.isEmpty(yesterIncome)) {
            return yesterIncome.divide(new BigDecimal(Constants.BALANCE_UNIT), 2, RoundingMode.HALF_EVEN);
        }
        return new BigDecimal("0");
    }

    public BigDecimal getWeeklyIncome() {
        if (!ObjectUtils.isEmpty(weeklyIncome)) {
            return weeklyIncome.divide(new BigDecimal(Constants.BALANCE_UNIT), 2, RoundingMode.HALF_EVEN);
        }
        return new BigDecimal("0");
    }

    public BigDecimal getMonthlyIncome() {
        if (!ObjectUtils.isEmpty(monthlyIncome)) {
            return monthlyIncome.divide(new BigDecimal(Constants.BALANCE_UNIT), 2, RoundingMode.HALF_EVEN);
        }
        return new BigDecimal("0");
    }

    public BigDecimal getTotalIncome() {
        if (!ObjectUtils.isEmpty(totalIncome)) {
            return totalIncome.divide(new BigDecimal(Constants.BALANCE_UNIT), 2, RoundingMode.HALF_EVEN);
        }
        return new BigDecimal("0");
    }
}
