package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/04.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetAppInfoReq extends PageReq {

    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("搜索关键字（应用名或包名）")
    private String searchKey;
}
