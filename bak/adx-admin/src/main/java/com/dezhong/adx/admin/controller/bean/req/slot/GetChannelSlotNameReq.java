package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.util.StringUtils;

/**
 * @author by cjf on 2021/05/29.
 */
@Data
public class GetChannelSlotNameReq {
    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("应用类型")
    private Integer appType;

    @ApiModelProperty("删除状态，0 表示删除，1 表示开启")
    private Integer deleted;

    @ApiModelProperty("搜索关键字")
    private String searchKey;

    public String getSearchKey() {
        if (StringUtils.hasText(searchKey)) {
            return searchKey.trim();
        }
        return searchKey;
    }
}
