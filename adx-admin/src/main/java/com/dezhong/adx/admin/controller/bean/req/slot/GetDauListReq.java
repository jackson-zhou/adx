package com.dezhong.adx.admin.controller.bean.req.slot;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.apache.commons.lang.time.DateUtils;
import springfox.documentation.annotations.ApiIgnore;

import java.util.Date;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain=true)
public class GetDauListReq  extends PageReq {

    @ApiModelProperty("dau名称搜索")
    private String dauName;

    @ApiModelProperty("查询的天起始 yyyyMMdd")
    private String startTime;


    @ApiModelProperty("查询的天结束 yyyyMMdd")
    private String endTime;

    @ApiModelProperty("状态 0 启动  1  停用")
    private Integer status;
}
