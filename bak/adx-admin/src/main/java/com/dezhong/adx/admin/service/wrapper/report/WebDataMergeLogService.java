package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.res.report.BaseDataMergeRes;
import com.dezhong.adx.admin.dao.entity.WebDataMergeLog;

import java.util.Date;

public interface WebDataMergeLogService extends IService<WebDataMergeLog> {
    BaseDataMergeRes getMaxCreateTime();

    int updateBizState(Date createTime);
}
