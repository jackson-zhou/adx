package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author Created by Szl on
 * @date 2021/11/8 16:44
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CreativeStatusReq extends PageReq {
    @ApiModelProperty("提供 标题，创意编号,预算名称 进行模糊搜索")
    private String  searchKey;

    @ApiModelProperty("提供 所属编号预算")
    private Integer dspId;

    @ApiModelProperty("提供 创意类型")
    private Integer creativeType;

    @ApiModelProperty("提供 尺寸编号")
    private Integer tpid;

    @ApiModelProperty("提供 管理员的审核状态：0-未审核 1-已通过 2-未通过")
    private Integer creativeStatus;

    @ApiModelProperty("提供 第三方状态 0-未审核 1-已通过 2-未通过 3-部分通过 4-部分未通过")
    private Integer cert;
}
