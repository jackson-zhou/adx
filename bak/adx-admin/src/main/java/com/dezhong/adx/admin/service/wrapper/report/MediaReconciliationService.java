package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.AddBillUrlReq;
import com.dezhong.adx.admin.controller.bean.req.report.BillStateReq;
import com.dezhong.adx.admin.controller.bean.req.report.MediaReconciliationReq;
import com.dezhong.adx.admin.controller.bean.res.report.MediaReconciliationRes;

/**
 * Created by Szl on 2021/10/28 12:15
 */
public interface MediaReconciliationService {
    /**
     * 查询对账单
     * @param req MediaReconciliationReq
     * @return MediaReconciliationRes
     */
    Page<MediaReconciliationRes> getMediaReconciliationList(MediaReconciliationReq req);

    /**
     * 添加文件路径
     * @param req AddBillUrlReq
     */
    void uploadBillFile(AddBillUrlReq req);

    /**
     * 修改开票状态
     * @param req BillStateReq
     */
    void isState(BillStateReq req);
}
