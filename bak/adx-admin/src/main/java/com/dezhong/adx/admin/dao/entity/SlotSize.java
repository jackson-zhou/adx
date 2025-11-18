package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/9/29 10:30
 */
@Data
@Builder
@TableName("web_slot_size")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotSize  extends Model<SysMenu> {
    /**
     * 查询广告大小
     */

    //广告大小编号
    @TableId
    private Integer sizeId;

    //广告大小
    private String slotSize;

    //热度排序
    private BigInteger onTheOrder;
}
