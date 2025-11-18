package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2023/03/17.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetClkCoordRes {

    @ApiModelProperty("坐标数据")
    private List<ClkData> data;
    @ApiModelProperty("未替换坐标")
    private Long errorNotReplaced;
    @ApiModelProperty("点击坐标值超出广告位范围")
    private Long errorOutOfRange;
    @ApiModelProperty("点击坐标数值非数值")
    private Long errorNonNumeric;
    @ApiModelProperty("点击坐标数值非整形")
    private Long errorNonPlastic;


    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ClkData {
        private Integer x;
        private Integer y;
    }
}



