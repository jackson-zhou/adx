package com.dezhong.adx.admin.controller.bean.req.slot;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@Accessors(chain=true)
public class GetOneDauConfigReq{


    @ApiModelProperty("ID")
    private Integer dauId;


}
