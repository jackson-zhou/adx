package com.dezhong.adx.admin.service.impl.slot;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.ConfigureTrafficInBatchesData;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.SlotAuditReq;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.DownConfigureTrafficInBatchesRes;
import com.dezhong.adx.admin.controller.bean.res.slot.*;
import com.dezhong.adx.admin.dao.entity.*;
import com.dezhong.adx.admin.dao.mapper.*;
import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.FlowReportUploadDataListener;
import com.dezhong.adx.admin.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 广告位流量配置(WebSlotFlow)表服务实现类
 *
 * @author cjf
 * @since 2021-08-03 17:09:41
 */
@Slf4j
@Service("webSlotFlowService")
public class SlotFlowServiceImpl extends ServiceImpl<SlotFlowMapper, SlotFlow> implements SlotFlowService {

    @Resource
    private SlotFlowMapper mapper;
    @Resource
    private StringRedisTemplate redis;
    @Resource
    private SlotInfoMapper slotInfoMapper;
    @Resource
    private SlotDspMapper dspMapper;
    @Resource
    private UserDspMapper userDspMapper;
    @Resource
    private WebsiteMessageService websiteMessageService;
    @Resource
    private BudgetTypeMapper budgetTypeMapper;
    @Resource
    private TokenService tokenService;

    @Override
    public void downBatchTemplate(HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownConfigureTrafficInBatchesRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<DownConfigureTrafficInBatchesRes> downConfigureTrafficInBatchesResList = new ArrayList<>();
            DownConfigureTrafficInBatchesRes downConfigureTrafficInBatchesRes = new DownConfigureTrafficInBatchesRes();
            downConfigureTrafficInBatchesRes.setDspSlotId(5);
            downConfigureTrafficInBatchesRes.setSlotId(9194201);
            downConfigureTrafficInBatchesRes.setFlowSize(80000);
            downConfigureTrafficInBatchesRes.setFlowType(1);
            downConfigureTrafficInBatchesRes.setChannelBidfloor(100);
            downConfigureTrafficInBatchesRes.setProfitRate(23);
            downConfigureTrafficInBatchesRes.setStartTime("2022-02-23");
            downConfigureTrafficInBatchesRes.setEndTime("2025-02-17");
            downConfigureTrafficInBatchesResList.add(downConfigureTrafficInBatchesRes);
            //写入数据
            writer.write(downConfigureTrafficInBatchesResList, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_BATCH_TEMPLATE, e);
        }
    }

    @Override
    public void importFlowReportData(FlowBatchImportReq req) {
        FlowReportUploadDataListener flowReportUploadDataListener = new FlowReportUploadDataListener();
        ExcelReader excelReader = null;
        try {
            excelReader = EasyExcel.read(req.getFile().getInputStream(), ConfigureTrafficInBatchesData.class, flowReportUploadDataListener).build();
            // 构建一个sheet 这里可以指定名字或者no
            ReadSheet readSheet = EasyExcel.readSheet(0).build();
            // 读取一个sheet
            excelReader.read(readSheet);
            if (CollectionUtils.isNotEmpty(flowReportUploadDataListener.message)) {
                throw new ServiceException(SystemErrorEnum.IMPORT_DATE_ERROR, String.join("__", flowReportUploadDataListener.message));
            }
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("importLedgerReportData error:{}", e.getMessage(), e);
            throw new ServiceException(SystemErrorEnum.IMPORT_BILLING_DATA_EXCEPTION, flowReportUploadDataListener.toString(), e);
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
    }

    @Override
    public Integer getSlotOrder(Integer slotId) {
        return mapper.getSlotOrder(slotId);
    }

    @Override
    public void durationOfFlow() {
        try {
            StringBuilder textMsg = new StringBuilder();

            StringBuilder textMsg2 = new StringBuilder();

            TheDateIsAnIntegerUtil dateToInt = new TheDateIsAnIntegerUtil();

            Integer timeHour = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));

            QueryWrapper<SlotFlow> qw = new QueryWrapper<>();
            qw.eq("delivery_status", 0);
            //将三天内 要过期 或 已经过期的流量做提醒
            qw.gt("end_time", dateToInt.intToDate(timeHour - 3));
            qw.le("end_time", dateToInt.intToDate(timeHour));
            List<SlotFlow> slotFlowList = mapper.selectList(qw);


            for (SlotFlow sf : slotFlowList) {
                if (sf.getEndTime() != null && !"".equals(sf.getEndTime())) {
                    int sky = dateToInt.dateToInt(sf.getEndTime().toString()) - timeHour;


                    SlotDsp slotDsp = dspMapper.selectById(sf.getDspSlotId());
                    UserDsp userDsp = userDspMapper.selectById(slotDsp.getDspId());
                    SlotInfo slotInfo = slotInfoMapper.selectOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId, sf.getSlotId()));
                    if (sky >= 0 && sky <= 1) {
                        textMsg2.append("<br /><br /><div style=\"text-align: center;\"><font color=\"#ff99cc\" size=\"4\">广告编号为：")
                                .append(sf.getSlotId())
                                .append("</font></div>")
                                .append("<div style=\"text-align: center;\"><font color=\"#ff99cc\" size=\"4\">广告名称为：")
                                .append(slotInfo.getSlotName())
                                .append("</font></div>")
                                .append("<div style=\"text-align: center;\"><font color=\"#ff99cc\" size=\"4\">DSP名称为：")
                                .append(userDsp.getDspName())
                                .append("</font></div>")
                                .append("<div style=\"text-align: center;\"><font color=\"#ff99cc\" size=\"4\">DSP广告名称为：")
                                .append(slotDsp.getDspSlotName())
                                .append("</font></div>")
                                .append("<div style=\"text-align: center;\"><font color=\"#ff99cc\" size=\"4\">的流量配置剩余：")
                                .append(sky)
                                .append("天后过期</font></div>");
                    } else {
                        textMsg.append("<br /><br /><div style=\"text-align: center;\"><span style=\"color: rgb(255, 0, 0); font-size: large;\">广告编号为：")
                                .append(sf.getSlotId())
                                .append("</span></div>")
                                .append("<div style=\"text-align: center;\"><div><font size=\"4\" color=\"#ff0000\">广告名称为：")
                                .append(slotInfo.getSlotName())
                                .append("</font></div>")
                                .append("<div><font size=\"4\" color=\"#ff0000\">DSP名称为：")
                                .append(userDsp.getDspName())
                                .append("</font></div>")
                                .append("<div><font size=\"4\" color=\"#ff0000\">DSP广告名称为：")
                                .append(slotDsp.getDspSlotName())
                                .append("</font></div>")
                                .append("<div><font size=\"4\"><font color=\"#ff0000\">的流量配置已过期！</font></font></div></div>");
                    }
                }
            }
            if (!textMsg.toString().isEmpty()) {
                String sumText = "<div style=\"text-align: center;\"><font color=\"#ff0000\" size=\"5\">系统提示</font></div>" + textMsg + textMsg2 + "<div style=\"text-align: center;\"><font size=\"5\" color=\"#00ff00\">若不想再提醒某些数据，可将对应数据停止投放即可！</font></div><div style=\"text-align: center;\"><font size=\"5\" color=\"#00ff00\">此些数据只提醒三天，一天一次！</font></div>";
                websiteMessageService.sendEmail(sumText, 2);
                log.info("过期邮件通知发送成功！");
            }
        } catch (Exception e) {
            log.info("过期邮件通知发送失败！");
            throw new ServiceException(SystemErrorEnum.DURATION_OF_FLOW, e);
        }
    }

    @Override
    public void getAllSlotFLow() {

        try {
            Integer timeHour = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));

            StringBuilder textMsg = new StringBuilder();

            List<MatchingTrafficSetRes> mtsrInfo = new ArrayList<>();
            mtsrInfo.addAll(mapper.matchingTrafficSet(timeHour));
            mtsrInfo.addAll(mapper.matchingTrafficSetDsp(timeHour));
            for (MatchingTrafficSetRes mts : mtsrInfo) {
                double num1 = Double.parseDouble(String.valueOf(mts.getFlowSize()));
                double num2 = Double.parseDouble(String.valueOf(mts.getShowSmt()));

                if (num1 > 0) {
                    // 创建一个数值格式化对象
                    DecimalFormat decimalFormat = new DecimalFormat("0.00");

                    // 计算消耗的流量百分比
                    Double consumedPercentageFloat = (num2 / num1) * 100;
                    String result = decimalFormat.format(consumedPercentageFloat);

                    //只有 消耗流量超出百分之 95以上的 都发邮件提醒
                    if (Double.parseDouble(result) >= 95) {

                        boolean isNull = redis.opsForHash().putIfAbsent("admin{mailReminder}", mts.getSlotId() + "_" + mts.getDspSlotId() + "_" + mts.getFlowSize(), mts.getSlotId() + "_" + mts.getDspSlotId() + "_" + mts.getFlowSize());

                        log.info("流量是否满额邮件通知 >= 95%：{}", JSON.toJSONString(mts));

                        if (isNull) {

                            textMsg.append(" <tr>\n" + "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getChannelId())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getChannelName())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getSlotId())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getSlotName())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getDspId())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getDspName())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getDspSlotId())
                                    .append("                </td>")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(mts.getDspSlotName())
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(num1)
                                    .append("                </td>\n")
                                    .append("                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n")
                                    .append(num2)
                                    .append("                </td>\n")
                                    .append("            </tr>");
                        }
                    }
                }
            }

            if (!textMsg.toString().isEmpty()) {
                String sumText = "<div>\n" +
                        "    <div style=\"text-align: center; font-family: &quot;lucida Grande&quot;, Verdana, &quot;Microsoft YaHei&quot;;\">\n" +
                        "        <b>\n" +
                        "            <i>\n" +
                        "                <font size=\"6\" style=\"line-height: 54.4px; color: rgb(255, 0, 0);\">\n" +
                        "                    系统流量预警\n" +
                        "                </font>\n" +
                        "                <font size=\"4\" color=\"#333399\" style=\"line-height: 30.6px;\">\n" +
                        "                    ---若不想提醒某些数据停止投放即可！\n" +
                        "                </font>\n" +
                        "            </i>\n" +
                        "        </b>\n" +
                        "    </div>\n" +
                        "    <div style=\"font-family: &quot;lucida Grande&quot;, Verdana, &quot;Microsoft YaHei&quot;; text-align: center;\">\n" +
                        "        <font face=\"lucida Grande, Verdana\" style=\"line-height: 23.8px;\">\n" +
                        "            <br>\n" +
                        "        </font>\n" +
                        "    </div>\n" +
                        "    <table border=\"1\" cellpadding=\"10\" cellspacing=\"0\" align=\"center\" style=\"text-align: center; color: rgb(0, 0, 0); font-family: &quot;lucida Grande&quot;, Verdana, &quot;Microsoft YaHei&quot;; font-size: 14px;\">\n" +
                        "        <tbody>\n" +
                        "            <tr>\n" +
                        "                <th>\n" +
                        "                    渠道编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    渠道名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    广告位编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    广告位名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    DSP编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    DSP名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    DSP广告位编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    DSP广告位名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    已设置总量\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    已使用总量\n" +
                        "                </th>\n" +
                        "            </tr>" + textMsg +
                        "        </tbody>\n" +
                        "    </table>\n" +
                        "</div>";

                websiteMessageService.sendEmail(sumText, 2);
                log.info("流量是否满额邮件通知成功！");
            }
            redis.expire("admin{mailReminder}", MorningTimerUtil.getZeroPointS(), TimeUnit.SECONDS);
//            System.out.println("共发送了：" + nn + "次内容===============================================================");

        } catch (Exception e) {
            log.info("流量是否满额邮件通知失败！");
            throw new ServiceException(SystemErrorEnum.DURATION_OF_FLOW, e);
        }
    }

    @Override
    public Page<GetSlotFlowListRes> getSlotFLowList(GetSlotFlowListReq req) {
        Page<GetSlotFlowListRes> page = req.getPage(new Page<>(), "slot_id");
        page.setRecords(mapper.getSlotFlowList(page, req));
        return page;
    }

    @Override
    public GetSlotFlowListRes getSlotFlow(Integer slotId) {
        GetSlotFlowListReq req = new GetSlotFlowListReq();
        req.setSearchKey(slotId.toString());
        List<GetSlotFlowListRes> data = mapper.getSlotFlowList(null, req);
        if (CollectionUtil.isEmpty(data)) {
            return null;
        } else {
            return data.stream().findFirst().get();
        }
    }

    @Override
    @Transactional()
    public void addSlotFlow(AddSlotFlowReq req) {
        log.info("添加广告位流量配置req:{}", JSON.toJSONString(req));
        mapper.delete(new UpdateWrapper<>(SlotFlow.builder().slotId(req.getSlotId()).build()));
        List<SlotFlow> slotFlowList = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(req.getSlotFlow())) {
            req.getSlotFlow().forEach(item -> {
                SlotFlow slotFlow = SlotFlow.builder()
                        .slotId(req.getSlotId())
                        .dspSlotId(item.getDspSlotId())
                        .flowSize(item.getFlowSize())
                        .isEvenly(item.getIsEvenly())
                        .putTime(item.getPutTime())
                        .startTime(item.getStartTime())
                        .endTime(item.getEndTime())
                        .build();
                slotFlowList.add(slotFlow);
            });
        }
        this.saveBatch(slotFlowList);
        redis.convertAndSend(RedisConstants.DATA_UPDATE, req.getSlotId().toString());
    }

    /**
     * 配置广告位流量
     *
     * @param matchSetFlowReq matchSetFlowReq
     */
    @Override
    public synchronized void matchSetFlow(MatchSetFlowReq matchSetFlowReq) {
        try {
            log.info("配置广告位流量req:{},添加者：{}", JSON.toJSONString(matchSetFlowReq), tokenService.getAuthUser(ServletUtil.getRequest()).getUser().getAccountName());

            if (matchSetFlowReq.getSlotId() != null) {

                MatchSetFlowListRes res = matchSetFlowReq.getMatchSetFlowListRes();
                for (Integer dspSlotId : matchSetFlowReq.getDspSlotIds()) {

                    QueryWrapper<SlotFlow> qw = new QueryWrapper<>();
                    qw.eq("slot_id", matchSetFlowReq.getSlotId());
                    qw.eq("dsp_slot_id", dspSlotId);

                    if (!CollectionUtil.isNotEmpty(mapper.selectList(qw))) {
                        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
                        SlotFlow slotFlow = SlotFlow.builder()
                                .slotId(matchSetFlowReq.getSlotId())
                                .dspSlotId(dspSlotId)
                                .flowSize(matchSetFlowReq.getMatchSetFlowListRes().getFlowSize())
                                .flowType(res.getFlowType())
                                .isEvenly(res.getIsEvenly())
                                .startTime(res.getStartTime())
                                .endTime(res.getEndTime())
                                .putTime(res.getPutTime())
                                .slotOrder(res.getSlotOrder())
                                .channelBidfloor(res.getChannelBidfloor())
                                .profitRate(res.getProfitRate())
                                .dividedInto(res.getDividedInto())
                                .deduction(res.getDeduction())
                                .dspBidfloor(res.getDspBidfloor())
                                .requestLimits(res.getRequestLimits())
                                .sort(0)
                                .qps(res.getQps())
                                .autoPrice(res.getAutoPrice())
                                .phoneBrand(res.getPhoneBrand())
                                .handlers(loginRes.getUser().getAccountName())
                                .specificArea(res.getSpecificArea())
                                .areaId(res.getAreaId())
                                .keyword(res.getKeyword())
                                .rtaStatus(res.getRtaStatus())
                                .frequencyControlStatus(res.getFrequencyControlStatus())
                                .secondHandSize(res.getSecondHandSize())
                                .build();
                        mapper.insert(slotFlow);
                    }
                }
                redis.convertAndSend(RedisConstants.DATA_UPDATE, matchSetFlowReq.getSlotId().toString());
            } else {
                throw new ServiceException("添加流量配置异常，数据可能存在！");
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.MATCH_SET_FLOW, e);
        }
    }

    /**
     * 配置广告位流量
     *
     * @param req matchSetFlowReq
     */
    @Override
    public synchronized void matchSetFlow(DspSlotMatchSetFlowReq req) {
        try {
            log.info("配置广告位流量req:{},添加者：{}", JSON.toJSONString(req), tokenService.getAuthUser(ServletUtil.getRequest()).getUser().getAccountName());

            if (req.getDspSlotId() != null) {

                MatchSetFlowListRes res = req.getMatchSetFlowListRes();
                for (Integer slotId : req.getSlotIds()) {

                    QueryWrapper<SlotFlow> qw = new QueryWrapper<>();
                    qw.eq("slot_id", slotId);
                    qw.eq("dsp_slot_id", req.getDspSlotId());
                    if (!CollectionUtil.isNotEmpty(mapper.selectList(qw))) {
                        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
                        SlotFlow slotFlow = SlotFlow.builder()
                                .slotId(slotId)
                                .dspSlotId(req.getDspSlotId())
                                .flowSize(req.getMatchSetFlowListRes().getFlowSize())
                                .flowType(res.getFlowType())
                                .isEvenly(res.getIsEvenly())
                                .startTime(res.getStartTime())
                                .endTime(res.getEndTime())
                                .putTime(res.getPutTime())
                                .slotOrder(res.getSlotOrder())
                                .channelBidfloor(res.getChannelBidfloor())
                                .profitRate(res.getProfitRate())
                                .dividedInto(res.getDividedInto())
                                .deduction(res.getDeduction())
                                .dspBidfloor(res.getDspBidfloor())
                                .requestLimits(res.getRequestLimits())
                                .sort(0)
                                .rtaStatus(res.getRtaStatus())
                                .qps(res.getQps())
                                .autoPrice(res.getAutoPrice())
                                .phoneBrand(res.getPhoneBrand())
                                .handlers(loginRes.getUser().getAccountName())
                                .specificArea(res.getSpecificArea())
                                .areaId(res.getAreaId())
                                .secondHandSize(res.getSecondHandSize())
                                .build();
                        mapper.insert(slotFlow);
                    }
                }
                redis.convertAndSend(RedisConstants.DATA_UPDATE, req.getDspSlotId().toString());
            } else {
                throw new ServiceException("添加流量配置异常，数据可能存在！");
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.MATCH_SET_FLOW, e);
        }
    }

    /**
     * 修改广告流量配置
     *
     * @param updateMatchSetFlowReq updateMatchSetFlow
     */
    @Override
    public void updateMatchSetFlow(UpdateMatchSetFlowReq updateMatchSetFlowReq) {
        try {
            if (updateMatchSetFlowReq.getSlotId() != null) {
                LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
                SlotFlow slotFlow = BeanUtil.copyProperties(updateMatchSetFlowReq.getMatchSetFlowListRes(), SlotFlow.class);
                slotFlow.setHandlers(loginRes.getUser().getAccountName());

                if (slotFlow.getFlowId().equals(0)) {
                    QueryWrapper<SlotFlow> qw = new QueryWrapper<>();
                    if (!updateMatchSetFlowReq.getSlotId().equals(0)) {
                        qw.eq("slot_id", updateMatchSetFlowReq.getSlotId());
                    }
                    if (!updateMatchSetFlowReq.getDspSlotId().equals(0)) {
                        qw.eq("dsp_slot_id", updateMatchSetFlowReq.getDspSlotId());
                    }
                    mapper.update(slotFlow, qw);
                    log.info("批量修改（{}）配置广告位流量req:{},操作者：{}", !updateMatchSetFlowReq.getSlotId().equals(0) ? "渠道" : !updateMatchSetFlowReq.getDspSlotId().equals(0) ? "预算" : null, JSON.toJSONString(updateMatchSetFlowReq), tokenService.getAuthUser(ServletUtil.getRequest()).getUser().getAccountName());
                } else {
                    mapper.updateById(slotFlow);
                    log.info("修改配置广告位流量req:{},操作者：{}", JSON.toJSONString(updateMatchSetFlowReq), tokenService.getAuthUser(ServletUtil.getRequest()).getUser().getAccountName());
                }
            }
            redis.convertAndSend(RedisConstants.DATA_UPDATE, updateMatchSetFlowReq.getSlotId().toString());
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.UPDATE_MATCH_SET_FLOW, e);
        }
    }

    /**
     * 广告查询
     *
     * @return SlotManageRes
     */
    @Override
    public Page<SlotManageRes> slotManage(SlotManageReq slotManageReq) {
        try {
            Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
            for (BudgetType bt : budgetTypeMapper.selectList(null)) {
                budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
            }

            Page<SlotManageRes> page = slotManageReq.getPage(new Page<>(), "wsi.update_time");
            List<SlotManageRes> list = mapper.slotManage(page, slotManageReq);
            for (SlotManageRes time : list) {
                time.appTypeMap();
                String flag = "";
                if (CollectionUtil.isNotEmpty(time.getSlotFlowSetList())) {
                    for (SlotFlowSetRes slotFlowSetRes : time.getSlotFlowSetList()) {
                        if (StringUtils.hasText(slotFlowSetRes.getStartTime()) && StringUtils.hasText(slotFlowSetRes.getEndTime())) {
                            int a = DateJudgeUtil.DateJudge(slotFlowSetRes.getStartTime(), slotFlowSetRes.getEndTime());
                            if (a <= 7 && a > 0) {
                                flag = "即将过期";
                            } else if (a > 8) {
                                flag = "时间充足";
                            } else if (a <= 0) {
                                flag = "已过期";
                            }
                        }
                        time.setTest(flag);
                    }
                }

                if (!"".equals(time.getBudget()) && time.getBudget() != null) {
                    List<GetDspBudget> budgetNameIdList = new ArrayList<>();
                    String[] budgetIds = time.getBudget().split("[,，]");
                    for (String budgetId : budgetIds) {
                        if (!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null) {
                            budgetNameIdList.add(BeanUtil.copyProperties(budgetTypeMap.get(budgetId), GetDspBudget.class));
                        }
                    }
                    time.setBudgetNameIdList(budgetNameIdList);
                }
            }
//
//        list.forEach(item->{
//
//            String flag = "时间充足";
//            for (SlotFlowSetRes slotFlowSetRes : item.getSlotFlowSetList()) {
//                set.get
//                if( >7 ){
//                    flag = "快过期";
//                    break;
//                }
//            }
//            item.set
//        });s
            return page.setRecords(list);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.SLOT_MANAGE, e);
        }
    }

    /**
     * 根据slotId查询单条信息
     *
     * @param req slotOneManage
     * @return SlotOneManageRes
     */
    @Override
    public SlotOneManageRes slotOneManage(SlotOneManageReq req) {
        try {
            Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
            for (BudgetType bt : budgetTypeMapper.selectList(null)) {
                budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
            }

            SlotOneManageRes slotOneManageRes = mapper.slotOneManage(req);

            if (!"".equals(slotOneManageRes.getBudget()) && slotOneManageRes.getBudget() != null) {
                List<GetDspBudget> budgetNameIdList = new ArrayList<>();
                String[] budgetIds = slotOneManageRes.getBudget().split("[,，]");
                for (String budgetId : budgetIds) {
                    if (!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null) {
                        budgetNameIdList.add(BeanUtil.copyProperties(budgetTypeMap.get(budgetId), GetDspBudget.class));
                    }
                }
                slotOneManageRes.setBudgetNameIdList(budgetNameIdList);
            }

            slotOneManageRes.setSlotOneFlowSetList(mapper.SlotOneFlowSet(req));
            return slotOneManageRes;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.SLOT_ONE_MANAGE, e);
        }
    }

    /**
     * 根据DspSlotId查询单条信息
     *
     * @param req slotOneManage
     * @return SlotOneManageRes
     */
    @Override
    public DspSlotOneManageRes slotOneManage(DspSlotOneManageReq req) {
        try {
            Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
            for (BudgetType bt : budgetTypeMapper.selectList(null)) {
                budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
            }

            DspSlotOneManageRes dspSlotOneManageRes = mapper.dspSlotOneManage(req);

            if (!"".equals(dspSlotOneManageRes.getBudget()) && dspSlotOneManageRes.getBudget() != null) {
                List<GetDspBudget> budgetNameIdList = new ArrayList<>();
                String[] budgetIds = dspSlotOneManageRes.getBudget().split("[,，]");
                for (String budgetId : budgetIds) {
                    if (!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null) {
                        budgetNameIdList.add(BeanUtil.copyProperties(budgetTypeMap.get(budgetId), GetDspBudget.class));
                    }
                }
                dspSlotOneManageRes.setBudgetNameIdList(budgetNameIdList);
            }
            dspSlotOneManageRes.setDspSlotOneFlowSetList(mapper.dspSlotOneFlowSet(req));
            return dspSlotOneManageRes;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.SLOT_ONE_MANAGE, e);
        }
    }

    @Override
    public void slotAudit(List<SlotAuditReq> req) {
        for (SlotAuditReq sar : req) {
            QueryWrapper<SlotInfo> qw = new QueryWrapper<>();
            qw.eq("slot_id", sar.getSlotId());
            SlotInfo slotInfo = SlotInfo.builder()
                    .isEnable(sar.getIsEnable())
                    .reason(sar.getAudit())
                    .build();
            slotInfoMapper.update(slotInfo, qw);
        }
    }

    @Override
    public void reviseSlotState(SlotStatusReq req) {
        UpdateWrapper<SlotInfo> wrapper = new UpdateWrapper<>();
        wrapper.eq("slot_id", req.getSlotId());
        wrapper.set("is_deleted", req.getSlotStatus());
        slotInfoMapper.update(null, wrapper);
    }
}
