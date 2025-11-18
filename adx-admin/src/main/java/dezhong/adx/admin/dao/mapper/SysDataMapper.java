package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.controller.bean.res.report.GetSystemListRes;
import com.dezhong.adx.admin.dao.entity.DictData;

import java.util.List;

/**
 * Created by Szl on 2021/9/30 17:39
 */
public interface SysDataMapper extends BaseMapper<DictData> {
    /**
     * 获取字典中的系统操作类型
     * @return
     */
    List<GetSystemListRes> getSystemList();
}
