package com.dezhong.adx.admin.controller.bean.req.subject;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by szl on 2023/6/6 14:32.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetSubjectListReq extends PageReq {
    @ApiModelProperty("主体名称")
    private String subjectName;
    @ApiModelProperty("主体类型")
    private Integer subjectType;
    @ApiModelProperty("签约主体")
    private Integer contractingPartyId;
}
