package com.dezhong.adx.admin.controller.bean.res.app;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2021/11/30 12:13
 */
@Data
public class IqiyiDataRes {

    @ApiModelProperty("app")
    private String app;

    @ApiModelProperty("date")
    private String date;

    @ApiModelProperty("dsp")
    private String dsp;
    @ApiModelProperty("os")
    private String os;

    @ApiModelProperty("show")
    private long show;


    @ApiModelProperty("tag_id")
    private String tag_id;

    @ApiModelProperty("adslot")
    private String adslot;


    @ApiModelProperty("click")
    private int click;

}
