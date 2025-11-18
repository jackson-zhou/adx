package com.dezhong.adx.admin.jobhandler;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.SubjectCollectService;
import com.dezhong.adx.admin.service.wrapper.contract.ContractFormService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidReqInfoService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidResInfoService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidService;
import com.dezhong.adx.admin.service.wrapper.report.*;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.service.wrapper.slot.WebCoordDefineService;
import com.dezhong.adx.admin.util.DateUtil;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 * 报表定时器
 *
 * @author by cjf on 2021/04/23.
 */
@Async
@Slf4j
@Component
public class ReportJob {

    private final static Logger elog = LoggerFactory.getLogger(ReportJob.class);

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private ReportService reportService;
    @Resource
    private DistMatCoverDataService distMatCoverDataService;
    @Resource
    private SlotFlowService slotFlowService;
    @Resource
    private ReportDistService reportDistService;
    @Resource
    private ReportMatMapper reportMatMapper;
    @Resource
    private LogBidService logBidService;
    @Resource
    private ReportMatService reportMatService;
    @Resource
    private SlotInfoService slotInfoService;
    @Resource
    private LogBidReqInfoService logBidReqInfoService;
    @Resource
    private LogBidResInfoService logBidResInfoService;
    @Resource
    private ReportDetailService reportDetailService;
    @Resource
    private ReportSecondhandService reportSecondhandService;
    @Resource
    private ContractFormService contractFormService;

    @Resource
    private WebReportChannelSlotService webReportChannelSlotService;
    @Resource
    private ReportRuleService reportRuleService;
    @Resource
    private SubjectCollectService subjectCollectService;
    @Resource
    private WebCoordDefineService webCoordDefineService;

    @XxlJob("subjectCollectMerge")
    public void subjectCollectMerge(){
        try {
            XxlJobHelper.log("subjectCollectMerge start");
            subjectCollectService.subjectCollectMerge();
            XxlJobHelper.log("subjectCollectMerge end");
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }


    // 每月执行一次。  // 0 0 0 1 * ?
    @XxlJob("replacementReport")
    public void replacementReport() {
        //String lockKey = "rtb{consumeReport}";
        while (true){
            //Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
            //if (check != null && check){
                String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MINUTES)
                        .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR));
                try{
                    logBidService.updateTable("log_bid"+groupTime);
                } catch (BadSqlGrammarException e){
                    //log.info(e.getCause()+":新表已经创建完毕");
                    XxlJobHelper.log(e.getCause()+":新表已经创建完毕");
                    XxlJobHelper.handleFail(e.getCause()+":新表已经创建完毕");
                    return;
                } /*finally {
                    redis.delete(lockKey);
                }*/
            //}
        }
    }

    /**
     * 每五分钟录入一次啊秒针过滤出来的数据（redis中获取）
     */
    @XxlJob("secondHandReminder")
    public void secondHandReminder(){
/*        String lockKey = "admin{secondHandReminder}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("secondHandReminder start");
            reportSecondhandService.secondHandEntry();
            XxlJobHelper.log("secondHandReminder end");
        } catch (Exception e) {
            //elog.error("secondHandReminder error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

    /**
     * 每小时零十分先聚合上个小时的数据，再提醒上个小时的数据，避免还没聚合的数据被提醒两次
     */
    @XxlJob("groupSecondhandAndSecondHandWarning")
    public void groupSecondhandAndSecondHandWarning(){
/*        String lockKey = "admin{groupSecondhandAndSecondHandWarning}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("groupSecondhand start");
            //数据现先聚合
            reportSecondhandService.groupSecondhand(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN))), 0);
            //聚合后提醒，避开未聚合的数据提醒两次
            reportSecondhandService.secondHandWarning();
            XxlJobHelper.log("groupSecondhand end");
        } catch (Exception e) {
            //elog.error("groupSecondhand error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

    /**
     * 每小时合并一次数据
     */
    @XxlJob("groupReport")
    public void groupReport() {
/*        String lockKey = "admin{groupReport}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("groupReport start");
            String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
            //groupTime = "2021082608";
            reportService.groupCpmReport(groupTime, 0);
            XxlJobHelper.log("groupReport end");
        } catch (Exception e) {
            //elog.error("groupReport error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail();
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }



    @XxlJob("groupReportMinute")
    public void groupReportMinute() {
/*        String lockKey = "admin{groupReportMinute}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 50, TimeUnit.SECONDS);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("groupReportMinute start");
            log.info("groupReportMinute start");
            /*String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -2, ChronoUnit.MINUTES)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_MINUTES_PATTERN));*/
            String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MINUTES)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.NORM_DATETIME_PATTERN));
            reportService.groupCpmReportMinute(groupTime, 0);
            XxlJobHelper.log("groupReportMinute end");
            log.info("groupReportMinute end");
        } catch (Exception e) {
            elog.error("groupReportMinute error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }


    /**
     * 每小时统计渠道   请求   展示   点击  同比下滑50%发送邮件通知运营。0 10 * * * ?
     */
    @XxlJob("downWarning")
    public void downWarning() {

/*        String lockKey = "admin{downWarning}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            redis.unlink(lockKey);
            return;
        }*/

        String today = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
        String yesterday = LocalDateTimeUtil.offset(LocalDateTime.now().plusDays(-1), -1, ChronoUnit.HOURS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
        // yesterday = "2022061617";
        // today = "2022061717";
        try {
            reportMatService.downWarning(today,yesterday);
            // log.info("下滑预警邮箱提醒成功！");
            XxlJobHelper.log("下滑预警邮箱提醒成功！");
        } catch (Exception e) {
/*            log.error("下滑预警邮箱提醒失败！,error:{}",e.getMessage(),e);
            e.printStackTrace();*/
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail("下滑预警邮箱提醒失败！,error:"+e.getMessage());
        }
    }


    /**
     * 每小时合并一次数据 CPD报表
     */
    @XxlJob("groupReportDist")
    public void groupReportDist() {
/*        String lockKey = "admin{groupReportDist}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("开始聚合 Dist 报表");
            String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
            reportDistService.groupReportDist(groupTime, 0);
            XxlJobHelper.log("聚合 Dist 报表结束");
        } catch (Exception e) {
            //elog.error("Dist报表聚合异常:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail("Dist报表聚合异常:"+e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

    /**
     * 每天凌晨 2 点覆盖一次数据
     */
    @XxlJob("coverData")
    public void coverData() {
        try {
            Integer timeHour = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));
            XxlJobHelper.log("开始聚合结算管理任务！！！");
            distMatCoverDataService.getMatList(timeHour);
            distMatCoverDataService.getDistList(timeHour);
            XxlJobHelper.log("聚合结束结算管理任务！！！");
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
            //elog.error("groupReport error:{}", e.getMessage(), e);
        }
    }

    /**
     * 每十分钟，查询一次首页面板的数据
     */
    @XxlJob("quiryAdminMatHome")
    public void quiryAdminMatHome() {
        XxlJobHelper.log("查询一次首页面板数据开始");
        String endTime = DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN);
        String startTime = DateUtil.offsetDay(new Date(), -30).toString(DatePattern.PURE_DATE_PATTERN);
        redis.opsForValue().set("home:data:AdminMatTotalIncome", JSON.toJSONString(reportMatMapper.getAdminMatTotalIncome()));
        redis.opsForValue().set("home:data:AdminMatDashboard", JSON.toJSONString(reportMatMapper.getAdminMatDashboard(startTime, endTime)));
        XxlJobHelper.log("查询一次首页面板数据结束");
    }

    /**
     * 每十分钟，检查一次
     */
    @XxlJob("headerEarlyWarning")
    public void headerEarlyWarning() {
        XxlJobHelper.log("预警带headerz广告位开始");
        slotInfoService.headerEarlyWarning();
        webCoordDefineService.macroReplacementWarning();
        XxlJobHelper.log("预警带headerz广告位结束");
    }

    /**
     * 每天0点检查一次
     */
    @XxlJob("durationOfFlow")
    public void durationOfFlow() {
        XxlJobHelper.log("合同到期提醒 开始");
        slotFlowService.durationOfFlow();
        try {
            contractFormService.expirationWarning();
            XxlJobHelper.log("合同到期提醒 结束");
        }catch (Exception e){
            //throw new ServiceException(SystemErrorEnum.EXPIRATION_WARNING, e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    /**
     * 每天0点检查一次
     */
    @XxlJob("deleteLogBidReqInfo")
    public void deleteLogBidReqInfo() {
        logBidReqInfoService.deleteLogBidReqInfo();
    }

    /**
     * 每天0点检查一次
     */
    @XxlJob("deleteLogBidResInfo")
    public void deleteLogBidResInfo() {
        logBidResInfoService.deleteLogBidResInfo();
    }

    @XxlJob("countFillTheNotice")
    public void countFillTheNotice() {
        reportMatService.countFillTheNotice();
    }

    /**
     * 每过十分钟检查一次
     */
    @XxlJob("detection")
    public void detection() throws Exception {
        slotFlowService.getAllSlotFLow();
    }

    /**
     * 每月10号执行同步对账明细，以及月度结算的数据
     */
    @XxlJob("collect")
    public void collect() {
        reportDetailService.listTheAggregationDetail(null);
    }




    // 每小时聚合一次渠道广告位请求报表。  聚合上一小时的数据。   // 一小时执行一次  0 30 * * * ?           测试用10秒  0/10 * * * * ?
    @XxlJob("groupChannelRealReqReport")
    public void groupChannelRealReqReport() {
/*        String lockKey = "admin{groupChannelRealReqReport}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 50, TimeUnit.SECONDS);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("groupChannelRealReqReport start");
            // 上一小时时间。
            String yyyyMMddHH = cn.hutool.core.date.DateUtil.format(DateUtil.offsetHour(new Date(), -1), "yyyyMMddHH");
            webReportChannelSlotService.groupChannelRealReqReport(yyyyMMddHH,0);
            XxlJobHelper.log("groupChannelRealReqReport end");
        } catch (Exception e) {
            //elog.error("groupChannelRealReqReport error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

    // 每分钟聚合一次真实请求报表    测试用10秒  0/10 * * * * ?
    @XxlJob("groupChannelRealReqReportByMinute")
    public void groupChannelRealReqReportByMinute() {
/*        String lockKey = "admin{groupChannelRealReqReportByMinute}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 50, TimeUnit.SECONDS);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("groupChannelRealReqReportByMinute start");
            // 上一分钟时间字符串。
            String yyyyMMddHH = cn.hutool.core.date.DateUtil.format(DateUtil.offsetMinute(new Date(), -1), "yyyyMMddHHmm");
            webReportChannelSlotService.groupChannelRealReqReportByMinute(yyyyMMddHH,0);
            XxlJobHelper.log("groupChannelRealReqReportByMinute end");
        } catch (Exception e) {
            //elog.error("groupChannelRealReqReportByMinute error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }


    // 每二十分钟聚合一次广点通规则过滤比例
    @XxlJob("groupReportRule")
    public void groupReportRule() {
        try {
            XxlJobHelper.log("groupReportRule start");
            reportRuleService.groupReportRule(LocalDateTimeUtil.format(LocalDateTime.now(), DatePatternExpand.PURE_DATETIME_HOUR_PATTERN), 0);
            XxlJobHelper.log("groupReportRule end");
        } catch (Exception e) {
            //elog.error("groupReportRule error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    // 每二十分钟聚合一次广点通规则过滤比例
    @XxlJob("groupReportRuleAll")
    public void groupReportRuleAll() {
        try {
            XxlJobHelper.log("groupReportRuleAll start");
            reportRuleService.groupReportRuleAll(LocalDateTimeUtil.format(LocalDateTime.now(), DatePatternExpand.PURE_DATETIME_HOUR_PATTERN), 1);
            XxlJobHelper.log("groupReportRuleAll end");
        } catch (Exception e) {
            //elog.error("groupReportRule error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }
}
