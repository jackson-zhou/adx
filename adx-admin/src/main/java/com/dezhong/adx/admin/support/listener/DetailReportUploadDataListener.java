package com.dezhong.adx.admin.support.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dezhong.adx.admin.bean.DetailReportUploadData;
import com.dezhong.adx.admin.controller.bean.req.report.SynchronizeReq;
import com.dezhong.adx.admin.dao.entity.ReportDetail;
import com.dezhong.adx.admin.service.wrapper.report.ReportDetailService;
import com.dezhong.adx.admin.util.ApplicationUtil;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Szl on 2021/10/20 15:41
 * @author Hasee
 */
@Slf4j
public class DetailReportUploadDataListener extends AnalysisEventListener<DetailReportUploadData> {
    public List<String> message = new ArrayList<>();
    private final List<ReportDetail> list = new ArrayList<>();
    private final ReportDetailService reportDetailService;

    public DetailReportUploadDataListener() {
        reportDetailService = ApplicationUtil.getBean(ReportDetailService.class);
    }


    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data one row value. Is is same as {@link AnalysisContext#readRowHolder()}
     */
    @Override
    public void invoke(DetailReportUploadData data, AnalysisContext context) {
        list.add(createEntity(data));
    }


    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        try {
            log.info("所有数据解析完成,数据：{}", JSON.toJSONString(list));

            //创建 ReportDetail 实体集合 带方法底部可一次性执行添加
            List<ReportDetail> updateListData = new ArrayList<>();
            //创建 SynchronizeReq 实体集合 存储修改过的 渠道编号及时间，用于更新confluence数据条件
            List<SynchronizeReq> synchronizeReqList = new ArrayList<>();

            //将解析出来的数据集合进行遍历
            for(ReportDetail rl : list){
                //创建 MyBatisPlus 条件构造器
                QueryWrapper<ReportDetail> wrapper= new QueryWrapper<>();
                //添加广告编号 条件
                wrapper.eq("slot_id", rl.getSlotId());
                //添加广告修改时 的 日期
                wrapper.eq("report_date", rl.getReportDate());

                //查询关于 上面 广告编号与日期 的数据集合
                List<ReportDetail> reportLedgers = reportDetailService.list(wrapper);
                // reportLedgers集合不为空则执行
                if(reportLedgers != null){
                    //遍历查询出来后的 数据集合
                    for (ReportDetail rl2 : reportLedgers){
                        //判断相等广告编号与日期相同的情况下 与对账模式为：2的状态，2为未对账状态，只有未对账的数据才能被执行修改
                        if(rl2.getSlotId().equals(rl.getSlotId()) && rl2.getReportDate().equals(rl.getReportDate()) && rl2.getIsRight().equals(2)){
                            //打印修改钱的日志
                            log.info("广告编号为：{},时间为:{},未对账的数据执行修改！修改前数据：{}", rl2.getSlotId() , rl2.getReportDate() , rl2);
                            //创建出SynchronizeReq实体，将其放至循环 是避免 数值无限相同重置
                            SynchronizeReq synchronizeReq = new SynchronizeReq();
                            //设置 日期
                            synchronizeReq.setReportDate(rl.getReportDate());
                            //设置 渠道编号
                            synchronizeReq.setChannelId(rl.getChannelId());
                            //设置 广告编号
                            synchronizeReq.setSlotId(rl.getSlotId());
                            //添加到 synchronizeReqList 集合中
                            synchronizeReqList.add(synchronizeReq);
                            //使用 ReportDetail 实际 设置相对应修改的值
                            ReportDetail reportDetail = ReportDetail.builder()
                                    .reportId(rl.getReportId())
                                    .showSmtExpected(rl.getShowSmtExpected())
                                    .clkSmtExpected(rl.getClkSmtExpected())
                                    .expensesExpected(rl.getExpensesExpected())
                                    .build();
                            //添加至 updateListData 集合中
                            updateListData.add(reportDetail);
                        }else { //否则  对账状态不为 未对账的情况下 不给予修改
                            message.add("广告编号为：{"+rl2.getSlotId()+"}，时间为:{"+rl2.getReportDate()+"}，的数据非未对账状态，此数据无法导入修改！程序将继续执行未对账的数据！");
                            log.info("广告编号为：{},时间为:{},的数据非未对账状态，此数据无法导入修改！程序将继续执行未对账的数据！", rl2.getSlotId() , rl2.getReportDate());
                        }
                    }
                }
            }
            //根据编号批量修改数据
            reportDetailService.updateBatchById(updateListData);

            //必须等待 updateBatchById 执行完成 再调用  用于更新confluence
            reportDetailService.Synchronize(synchronizeReqList);
            log.info("存储数据库成功！");
        } catch (Exception e) {
            log.error("明细报表数据导入失败:{}", e.getMessage(), e);
            message.add(context.readSheetHolder().getSheetName() + "导入失败");
        } finally {
            list.clear();
        }
    }

    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        log.error("明细报表解析失败:{}", exception.getMessage(), exception);
        if (exception instanceof ExcelDataConvertException) {
            ExcelDataConvertException excelDataConvertException = (ExcelDataConvertException) exception;
            log.error("第{}行，第{}列解析异常", excelDataConvertException.getRowIndex(),
                    excelDataConvertException.getColumnIndex());
        }
        message.add(context.readSheetHolder().getSheetName() + "导入失败，异常：" + exception.getMessage());
        throw exception;
    }

    private ReportDetail createEntity(DetailReportUploadData data) {
        log.info("更新修改：{}", data);
        BigDecimal expensesExpected =new BigDecimal(data.getExpensesExpected());
        expensesExpected = expensesExpected.multiply(new BigDecimal(10000000));
        return ReportDetail.builder()
                .reportId(data.getReportId())
                .slotId(data.getSlotId())
                .channelId(data.getChannelId())
                .reportDate(data.getReportDate())
                .clkSmtExpected(data.getClkSmtExpected())
//                .downSmtExpected(data.getDownSmtExpected())
                .showSmtExpected(data.getShowSmtExpected())
                .expensesExpected(new BigInteger(expensesExpected.stripTrailingZeros().toPlainString()))
                .build();
    }
}