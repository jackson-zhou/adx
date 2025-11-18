package com.dezhong.adx.admin.controller.bean.req.slot;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/8 16:09
 */
@Data
public class AddVerifyInfoReq {
    @ApiModelProperty("广告创意ID")
    private Integer creativeId;
    @ApiModelProperty("adx ID")
    private Integer channelId;
    /** 审核状态 - 0待审核,1审核通过,2审核不通过,3禁用,4待上传' */
    @ApiModelProperty("审核状态 - 0未审核,1已审核,2-未通过")
    private Integer channelVerifyStatus;
    @ApiModelProperty("审核信息(审核失败原因)")
    private String verifyMsg;
}
