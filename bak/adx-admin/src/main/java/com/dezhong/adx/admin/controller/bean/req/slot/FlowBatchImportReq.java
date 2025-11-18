package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author Szl
 * @date 2022/2/23 19:38
 */
@Data
public class FlowBatchImportReq {
    @ApiModelProperty("上传Excel表格,必须是原下载的模板")
    private MultipartFile file;
}
