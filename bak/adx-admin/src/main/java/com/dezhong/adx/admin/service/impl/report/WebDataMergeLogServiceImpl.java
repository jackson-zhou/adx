package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.res.report.BaseDataMergeRes;
import com.dezhong.adx.admin.dao.entity.WebDataMergeLog;
import com.dezhong.adx.admin.dao.mapper.WebDataMergeLogMapper;
import com.dezhong.adx.admin.service.wrapper.report.WebDataMergeLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author by wenfang.shen on 2022/11/16
 */
@Service
@Slf4j
public class WebDataMergeLogServiceImpl extends ServiceImpl<WebDataMergeLogMapper, WebDataMergeLog> implements WebDataMergeLogService {

    @Override
    public BaseDataMergeRes getMaxCreateTime() {
        return baseMapper.getMaxCreateTime();
    }

    @Override
    public int updateBizState(Date createTime) {
        return baseMapper.updateBizState(createTime);
    }


}
