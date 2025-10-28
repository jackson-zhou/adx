package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/9/29 11:00
 */

@Data
@Builder
@TableName("web_budget_type")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotBudget extends Model<SysMenu> {
    @ApiModelProperty("广告预算编号")
    private Integer budgetId;

    @ApiModelProperty("广告预算名称")
    private String budgetName;

    //热度排序
    private BigInteger onTheOrder;
}
