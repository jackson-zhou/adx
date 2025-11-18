package com.dezhong.adx.admin.controller.bean.req.report;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author by cjf on 2022/01/06.
 */
@Data
public class ImportFielReq {
    private MultipartFile file;
}
