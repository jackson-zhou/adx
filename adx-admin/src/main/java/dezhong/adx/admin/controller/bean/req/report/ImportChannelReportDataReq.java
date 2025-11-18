package com.dezhong.adx.admin.controller.bean.req.report;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author by cjf on 2021/10/12.
 */
@Data
public class ImportChannelReportDataReq {
    private String startTime;
    private String endTime;
    private MultipartFile file;
}
