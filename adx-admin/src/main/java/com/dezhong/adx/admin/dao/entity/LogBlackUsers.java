package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * (LogBlackUsers)表实体类
 *
 * @author cjf
 * @since 2022-03-06 22:36:08
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_black_users")
@EqualsAndHashCode(callSuper = true)
public class LogBlackUsers extends Model<LogBlackUsers> {
    /** 日期 */
    private String dateRes;
    /** 用户编号 */
    private String userId;
    /** 黑名单类型
1.一分钟多个广告位曝光
2.一个imei 对应不同ua，mac 型号 */
    private Integer blackType;

}

