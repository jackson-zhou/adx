package com.dezhong.adx.admin.controller.bean.req.slot;

import com.baomidou.mybatisplus.annotation.TableId;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@Accessors(chain=true)
public class UpdateDauConfigReq{

    @ApiModelProperty("ID")
    private Integer dauId;
    @ApiModelProperty("设置dau名称")
    private String dauName;
    @ApiModelProperty("设dau数量")
    private Long dauNum;
    @ApiModelProperty("其他信息列表")
    private List<AddDauConfigInfoReq> addDauConfigInfos;
}
