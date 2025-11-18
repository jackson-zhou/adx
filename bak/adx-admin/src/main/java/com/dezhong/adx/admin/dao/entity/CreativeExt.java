package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 创意媒体扩展表(CreativeExt)表实体类
 *
 * @author cjf
 * @since 2021-11-17 14:13:07
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_creative_ext")
@EqualsAndHashCode(callSuper = true)
public class CreativeExt extends Model<CreativeExt> {
    /** 广告创意ID */
    private Integer creativeId;
    /** oppo创意订单 */
    private Integer oppoCrid;
    /**
     * meiTuMax创意订单
     */
    private String meiTuMaxCrid;
}

