package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * Created by Szl on 2021/10/17 10:18
 */
@Data
public class AutoClearBatchImportReq {
    @ApiModelProperty("上传Excel表格,必须是原下载的模板")
    private MultipartFile file;
}
