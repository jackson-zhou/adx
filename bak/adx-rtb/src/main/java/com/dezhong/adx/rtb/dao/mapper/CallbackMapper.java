package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.CpaLogData;
import com.dezhong.adx.rtb.dao.entity.Callback;

import java.util.List;

/**
 * 数据宽表(Callback)表数据库访问层
 *
 * @author cjf
 * @since 2024-05-16 15:46:14
 */
public interface CallbackMapper extends BaseMapper<Callback> {


    void addLogCallback(List<CpaLogData> datas);

    void addReport(List<CpaLogData> datas);
}

