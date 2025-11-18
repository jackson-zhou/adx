package com.dezhong.adx.admin.service.impl.report;

import com.dezhong.adx.admin.controller.bean.req.slot.SlotBudgetRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetSystemListRes;
import com.dezhong.adx.admin.dao.entity.DictData;
import com.dezhong.adx.admin.dao.mapper.SysDataMapper;
import com.dezhong.adx.admin.dao.mapper.SysMenuMapper;
import com.dezhong.adx.admin.service.wrapper.report.GetSystemListService;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/9/30 16:15
 */
@Service
public class GetSystemListServiceImpl implements GetSystemListService {
    @Resource
    private SysDataMapper sysDataMapper;

    @Override
    public List<GetSystemListRes> getSystemList(){
        List<GetSystemListRes> list = sysDataMapper.getSystemList();
        return BeanUtil.copyList(list , GetSystemListRes.class);
    }
}
