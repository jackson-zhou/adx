package com.dezhong.adx.admin.service.wrapper.ontheorder.log;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.LogBlackUsers;

/**
 * (LogBlackUsers)表服务接口
 *
 * @author cjf
 * @since 2022-03-06 22:36:08
 */
public interface LogBlackUsersService extends IService<LogBlackUsers> {

    /**
     * 加载黑名单数据
     */
    void loadBlackUser();

    /**
     * 每天定时计算黑名单过期数据
     */
    void resetBlackData();

    /**
     * 每天凌晨 8 跑滴滴有唤起用户
     */
    void loadDidiDpUser();
}

