package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * Created by Szl on 2021/9/24 14:59
 */
@Data
@Builder
@TableName("web_slot_type")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotType extends Model<SysMenu> {
    /**
     * 查询广告类型名称
     */

    @ApiModelProperty("类型编号")
    private Integer slotTypeId;
    @ApiModelProperty("类型名称")
    private String slotTypeName;
}
