package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;


/**
 * 基础城市表(WebBaseArea)
 * @author makejava
 * @since 2022-05-31 16:44:46
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_base_area")
@EqualsAndHashCode(callSuper = true)
public class WebBaseArea extends Model<WebBaseArea> {
    /**
     * 城市编码
     */
    @TableId
    private Integer cityCode;
    /**
     * 城市名称
     */
    private String cityName;
    /**
     * 父节点
     */
    private Integer parentId;

}

