package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.LogUserInfo;

import java.util.List;

/**
 * @author by cjf on 2021/04/23.
 */
public interface LogUserInfoService extends IService<LogUserInfo> {

    /**
     * 计算 ios 总条数
     */
    int getBiaduUserInfoCount(String date);

    List<LogUserInfo> getBiaduUserInfo(String date, int startPage, int endPage);

    void updateBaiduEfficientData(String pastDate, String nowDate);
}
