package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/10/11 11:01
 */
@Data
@Builder
@TableName("web_budget_type")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BudgetType extends Model<BudgetType> {
    @TableId
    //预算类型编号
    private Integer budgetId;
    //预算类型名称
    private String budgetName;
    //热度排序
    private BigInteger onTheOrder;
}
