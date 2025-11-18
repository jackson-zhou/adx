package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 设备品牌表(BrandModel)表实体类
 *
 * @author Szl
 * @since 2021-10-28 17:00:41
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_brand_model")
@EqualsAndHashCode(callSuper = true)
public class BrandModel extends Model<BrandModel> {
    /** 品牌号 */
    @TableId
    private Integer id;
    /** 层级 */
    private Integer level;
    /** 品牌名称 */
    private String name;
    /** 品牌名称（别名） */
    private String alias;
    /** 品牌父级id */
    private Integer pId;
}

