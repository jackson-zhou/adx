package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * (WebDauConfig) DAU配置表。
 *
 * @author makejava
 * @since 2022-12-01 18:51:12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_dau_config")
@EqualsAndHashCode(callSuper = true)
public class WebDauConfig extends Model<WebDauConfig> {
    /** 唯一自增主键。 */
    @TableId
    private Integer dauId;
    /** dau名称。 */
    private String dauName;

    private Long dauNum;
    /** 创建时间。 */
    private String createTime;
    /** 更新时间。 */
    private String updateTime;
    /** 最后操作人。 */
    private String updateBy;

    /** 状态。 默认 0  停用 1 */
    private String status;;
    /** 是否匀速投放0是1否 */
    private Integer uniformPut;
    /** 是否无视qps配置0 是 1否 */
    private Integer ignoreQps;

}

