package com.dezhong.adx.rtb.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 设备品牌表(BrandModel)表实体类
 *
 * @author cjf
 * @since 2022-02-11 17:12:56
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_brand_model")
@EqualsAndHashCode(callSuper = true)
public class BrandModel extends Model<BrandModel> {
    /** 品牌号 */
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

