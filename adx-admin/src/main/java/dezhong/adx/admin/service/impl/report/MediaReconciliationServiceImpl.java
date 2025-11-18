package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.AddBillUrlReq;
import com.dezhong.adx.admin.controller.bean.req.report.BillStateReq;
import com.dezhong.adx.admin.controller.bean.req.report.MediaReconciliationReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.MediaReconciliationRes;
import com.dezhong.adx.admin.dao.entity.ReportConfluence;
import com.dezhong.adx.admin.dao.mapper.ReportConfluenceMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.MediaReconciliationService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 结算管理媒体端
 * Created by Szl on 2021/10/28 12:15
 */
@Service
public class MediaReconciliationServiceImpl implements MediaReconciliationService {
    @Resource
    private ReportConfluenceMapper reportConfluenceMapper;

    @Resource
    private TokenService tokenService;


    /**
     * 查询 媒体端 对账单
     * @param req MediaReconciliationReq
     * @return MediaReconciliationRes
     */
    @Override
    public Page<MediaReconciliationRes> getMediaReconciliationList(MediaReconciliationReq req){
        try {

            int channelId = 0;

            List<MediaReconciliationRes> lists = new ArrayList<>();
            Page<MediaReconciliationRes> page = req.getPage(new Page<>() , "report_id");

            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            if (1 == loginRes.getUser().getAccountType()) {
                channelId = tokenService.getAccountTypeId();
            }
                for(MediaReconciliationRes mrr : reportConfluenceMapper.getMediaReconciliationList(page , req , channelId)){
                mrr.setExpensesExpected(new BigDecimal(mrr.getExpensesExpected().divide(new BigDecimal(10000000), 2 ,BigDecimal.ROUND_HALF_UP).toString()));
                lists.add(mrr);
            }
            return page.setRecords(lists);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_MEDIA_RECONCILIATION_LIST, e);
        }
    }

    /**
     * 添加/修改 文件路径
     * @param req AddBillUrlReq
     */
    @Override
    public void uploadBillFile(AddBillUrlReq req){
        try {
            if (req != null){
                ReportConfluence reportConfluence = ReportConfluence.builder()
                        .reportId(req.getReportId())
                        .isTicket(0)
                        .ticketUrl(req.getFileUrl())
                        .build();

                reportConfluenceMapper.updateById(reportConfluence);
            }
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.UPLOAD_BILL_FILE, e);
        }
    }

    /**
     * 修改开票状态
     * @param req BillStateReq
     */
    @Override
    public void isState(BillStateReq req){
        try {
//            List<ReportConfluence> reportConfluenceList = new ArrayList<>();

            ReportConfluence reportConfluence = BeanUtil.copyProperties(req , ReportConfluence.class);
//            ReportConfluence reportConfluence = ReportConfluence.builder()
//                    .reportId(req.getReportId())
//                    .isTicket(req.getIsTicket())
//                    .build();
//            reportConfluenceList.add(reportConfluence);

//            for (ReportConfluence rc : reportConfluenceList){
//                System.out.println(rc+"============================");
//            }



            reportConfluenceMapper.updateById(reportConfluence);    //根据ID执行修改
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.UPLOAD_BILL_FILE, e);    //捕获异常
        }
    }
}
