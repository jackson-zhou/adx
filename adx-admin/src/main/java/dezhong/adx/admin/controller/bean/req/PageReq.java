package com.dezhong.adx.admin.controller.bean.req;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.util.StringUtils;

import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class PageReq {

    /**
     * 页面显示条数
     */
    @NotNull(message = "pageSize 不允许为空")
    @ApiModelProperty(value = "每页显示条数", required = true)
    private Integer pageSize;
    /**
     * 页码
     */
    @NotNull(message = "pageNum 不允许为空")
    @ApiModelProperty(value = "当前页", required = true)
    private Integer pageNum;

    @ApiModelProperty(value = "ASC排序字段")
    private String asc;

    @ApiModelProperty(value = "DESC排序字段")
    private String desc;

    public <T> Page<T> getPage(Page<T> page, String defaultOrder) {
        page.setSize(pageSize);
        page.setCurrent(pageNum);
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
