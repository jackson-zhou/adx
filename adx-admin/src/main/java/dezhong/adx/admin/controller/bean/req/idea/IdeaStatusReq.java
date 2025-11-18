package com.dezhong.adx.admin.controller.bean.req.idea;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zby
 * @date 2022年5月27日
 */
@Data
public class IdeaStatusReq{
    @ApiModelProperty("创意ID")
    private Integer  ideaId;
    @ApiModelProperty("创意状态 1 开启   2 禁用  3 删除")
    private Integer ideaStatus;
}
