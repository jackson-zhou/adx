package com.dezhong.adx.admin.controller.bean.req.report;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * Created by Szl on 2021/10/16 16:59
 */
@Data
public class ImportLedgerReportDataReq {
    private MultipartFile file;
}
