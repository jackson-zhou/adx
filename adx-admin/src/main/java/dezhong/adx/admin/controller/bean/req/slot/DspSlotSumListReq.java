package com.dezhong.adx.admin.controller.bean.req.slot;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.util.StringUtils;

import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Szl
 * @date 2021/11/19 15:04
 */
@Data
public class DspSlotSumListReq {


    @ApiModelProperty("提供 开始查询时间")
    @NotNull(message = "开始查询时间 不为空")
    private Integer startTime;


    @NotNull(message = "结束查询时间 不为空")
    @ApiModelProperty("提供 结束查询时间")
    private Integer finishTime;


    @NotNull(message = "时段类型 不为空")
    @ApiModelProperty("提供 时段类型（1-按小时 2-按天 3-按月 4-按年）")
    private Integer timeType;


    @NotNull(message = "dspSlotId 不为空")
    @ApiModelProperty("提供 dspSlotId")
    private Integer dspSlotId;

    @ApiModelProperty(value = "DSP上游预算")
    private String budget;

    @ApiModelProperty(value = "ASC排序字段")
    private String asc;

    @ApiModelProperty(value = "DESC排序字段")
    private String desc;

    @ApiModelProperty("备注信息")
    private String remark;

    public <T> Page<T> getPage(Page<T> page, String defaultOrder) {
        List<OrderItem> orderItems = new ArrayList<>();
        if (StringUtils.hasText(asc)) {
            orderItems.add(OrderItem.asc(asc));
        } else if (StringUtils.hasText(desc)) {
            orderItems.add(OrderItem.desc(desc));
        } else if (StringUtils.hasText(defaultOrder)) {
            orderItems.add(OrderItem.desc(defaultOrder));
        }
        page.setOrders(orderItems);
        return page;
    }

}
