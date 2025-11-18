package com.dezhong.adx.admin.service.impl.report;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.DownDetailCFReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetConfluenceListReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateConfluenceAccountReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.DownDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.report.DownDetailMediaListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetConfluenceListRes;
import com.dezhong.adx.admin.dao.entity.ReportConfluence;
import com.dezhong.adx.admin.dao.entity.ReportDetail;
import com.dezhong.adx.admin.dao.mapper.ReportConfluenceMapper;
import com.dezhong.adx.admin.dao.mapper.ReportDetailMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ReportConfluenceService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Szl on 2021/10/24 11:16
 * @author Szl
 */
@Service
public class ReportConfluenceServiceImpl extends ServiceImpl<ReportConfluenceMapper, ReportConfluence> implements ReportConfluenceService {
    @Resource
    private ReportConfluenceMapper reportConfluenceMapper;

    @Resource
    private ReportDetailMapper reportDetailMapper;

    @Resource
    private TokenService tokenService;

    /**
     * 获取总汇表列表
     * @param req getConfluenceList
     * @return GetConfluenceListRes
     */
    @Override
    public Page<GetConfluenceListRes> getConfluenceList(GetConfluenceListReq req){
        try {
            List<GetConfluenceListRes> lists = new ArrayList<>();

            Page<GetConfluenceListRes> page = req.getPage(new Page<>() , "report_id");
            for (GetConfluenceListRes gf : reportConfluenceMapper.getConfluenceList(page , req)){
                gf.setExpenses(new BigDecimal(gf.getExpenses().divide(new BigDecimal(10000000),2 , BigDecimal.ROUND_HALF_UP).toString()));
                gf.setExpensesExpected(new BigDecimal(gf.getExpensesExpected().divide(new BigDecimal(10000000),2 , BigDecimal.ROUND_HALF_UP).toString()));
                lists.add(gf);
            }
            return page.setRecords(lists);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_CONFLUENCE_LIST, e);
        }
    }

    /**
     * 修改汇总结算状态
     * @param req UpdateConfluenceAccountReq
     */
    @Override
    public void updateAccount(UpdateConfluenceAccountReq req){
        try {
            ReportConfluence reportConfluenceNo = reportConfluenceMapper.selectById(req.getReportId());

            if (reportConfluenceNo.getIsRight() == 0){
                ReportConfluence reportConfluence = ReportConfluence.builder()
                        .reportId(req.getReportId())
                        .isAccount(req.getState())
                        .build();
                reportConfluenceMapper.updateById(reportConfluence);
            }else {
                throw new ServiceException("渠道为‘"+reportConfluenceNo.getChannelName()+"’的数据非已对账状态，不执行结算操作！");
            }
        }catch (ServiceException e) {
            throw e;
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.UPDATE_ACCOUNT, e);
        }
    }




    /**
     * 下载汇总明细
     * @param response downDetailCFList
     * @param req void
     */
    @Override
    public void downDetailCFList(HttpServletResponse response, DownDetailCFReq req){
        try{
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0,"sheet").head(DownDetailListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式

            //设置LoginRes 使用 工具类 ServletUtil
            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());

            //判断下载的用户是超级管理员 还是 普通用户等
            if(loginRes.getUser().getAccountType().equals(1) ){
                //如果是那么就将 渠道编号设置成 普通用户的编号
                req.setChannelId(tokenService.getAccountTypeId());
            }
            //写入数据
            writer.write(reportConfluenceMapper.downDetailCFList(req),sheet);
            writer.finish();       //关闭流
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_CF_LIST, e);
        }
    }

//    @Override
//    public void downDetailMediaList(DownDetailCFReq req, HttpServletResponse response) {
//        try{
//            //创建Excel表格样式
//            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
//            WriteSheet sheet = EasyExcel.writerSheet(0,"sheet").head(DownDetailMediaListRes.class)
//                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
//                    .build();    //设置一个拦截器给表格设置样式
//
//            //设置LoginRes 使用 工具类 ServletUtil
//            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
//
//            //判断下载的用户是超级管理员 还是 普通用户等
//            if(loginRes.getUser().getAccountType().equals(1) ){
//                //如果是那么就将 渠道编号设置成 普通用户的编号
//                req.setChannelId(tokenService.getAccountTypeId());
//            }
//
//
//            QueryWrapper<ReportDetail> qw = new QueryWrapper<>();
//
//            reportDetailMapper.selectList();
//            //写入数据
//            writer.write(reportConfluenceMapper.downDetailCFList(req),sheet);
//            writer.finish();       //关闭流
//        }catch (Exception e){
//            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_MEDIA_LIST, e);
//        }
//    }
}