package com.dezhong.adx.rtb.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author by wenfang.shen on 2022/12/5
 */

@Data
@Builder
@TableName("web_dau_config")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DauConfig extends Model<DauConfig> {
    private Integer dauId;
    private String dauName;
    private Integer dauNum;
    //创建时间
    private LocalDateTime createTime;
    //修改时间
    private LocalDateTime updateTime;
    private String updateBy;
    //是否匀速投放0是1否
    private Integer uniformPut;
}
