package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author by wenfang.shen on 2022/11/16
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_data_merge_log")
@EqualsAndHashCode(callSuper = true)
public class WebDataMergeLog extends Model<WebDataMergeLog> {
    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 合并数据
     */
    private Integer mergeDataSize;
    /**
     * 业务状态
     */
    private String bizState;
    /**
     * 新增时间
     */
    private Date createTime;
    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 时间间隔
     */
    private Integer timeInterval;
}
