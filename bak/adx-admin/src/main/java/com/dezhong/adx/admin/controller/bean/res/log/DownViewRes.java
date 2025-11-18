package com.dezhong.adx.admin.controller.bean.res.log;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.converters.string.StringImageConverter;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.net.URL;
import java.util.List;

/**
 * @author Szl
 * @date 2022/3/30 10:35
 */
@Data
@ContentRowHeight(40)
public class DownViewRes {



    @ApiModelProperty("渠道名称")
    @ExcelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("广告位名称")
    @ExcelProperty("广告位名称")
    private String slotName;


    @ApiModelProperty("DSP名称")
    @ExcelProperty("DSP名称")
    private String dspName;

    @ApiModelProperty("DSP广告位名称")
    @ExcelProperty("DSP广告位名称")
    private String dspSlotName;


    @ApiModelProperty("标题")
    @ExcelProperty("标题")
    private String title;

    @ExcelProperty("描述")
    @ApiModelProperty("描述")
    private String textDesc;

    @ExcelProperty("落地页")
    @ApiModelProperty("落地页")
    private String clickUrl;

    @ExcelProperty("图片地址")
    private String url;


    @ExcelProperty(value = "图片")
    @ApiModelProperty("图片")
    @ColumnWidth(30)
    private URL img;

    @ExcelProperty("尺寸")
    private String size;

}
