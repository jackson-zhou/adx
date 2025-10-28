package com.dezhong.adx.admin.service.wrapper.report;

import com.dezhong.adx.admin.controller.bean.res.report.GetSystemListRes;

import java.util.List;

/**
 * Created by Szl on 2021/9/30 16:11
 */
public interface GetSystemListService {
    /**
     * 获取字典中的系统操作类型
     * @return
     */
    List<GetSystemListRes> getSystemList();
}
