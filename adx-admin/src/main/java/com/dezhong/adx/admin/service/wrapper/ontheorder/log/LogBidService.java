package com.dezhong.adx.admin.service.wrapper.ontheorder.log;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.LogBid;

/**
 * RTB 数据宽表(LogBid)表服务接口
 *
 * @author Szl
 * @since 2022-02-14 18:43:51
 */
public interface LogBidService extends IService<LogBid> {
    void deleteLogBidInfo();

    void deleteLogBidData();

    /**
     * 修改log_bid表名，创建新的log_bid表。
     * @param newTableName
     */
    void updateTable(String newTableName);
}

