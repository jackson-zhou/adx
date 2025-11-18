package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * Created by Szl on 2021/10/20 17:49
 */
@Data
public class DetailBatchImportReq {
    @ApiModelProperty("上传Excel表格,必须是原下载的模板")
    private MultipartFile file;
}
