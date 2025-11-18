package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.controller.bean.res.report.BaseDataMergeRes;
import com.dezhong.adx.admin.dao.entity.WebDataMergeLog;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

public interface WebDataMergeLogMapper extends BaseMapper<WebDataMergeLog> {
    BaseDataMergeRes getMaxCreateTime();

    int updateBizState(@Param("createTime") Date createTime);
}
