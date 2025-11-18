package com.dezhong.adx.rtb.service.impl;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.*;
import com.dezhong.adx.rtb.constant.DatePatternExpand;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.controller.req.ReportReq;
import com.dezhong.adx.rtb.dao.entity.ReportRule;
import com.dezhong.adx.rtb.dao.entity.UserChannel;
import com.dezhong.adx.rtb.dao.entity.WebCoorDefineRtb;
import com.dezhong.adx.rtb.dao.mapper.CallbackMapper;
import com.dezhong.adx.rtb.dao.mapper.FeedbackMapper;
import com.dezhong.adx.rtb.dao.mapper.ReportMapper;
import com.dezhong.adx.rtb.index.impl.ChannelIndex;
import com.dezhong.adx.rtb.index.impl.SlotDspIndex;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.manager.RequestServiceManager;
import com.dezhong.adx.rtb.service.ErrWarningInfoService;
import com.dezhong.adx.rtb.service.ReportService;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.DateUtil;
import com.dezhong.adx.rtb.util.IpUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Pattern;

/**
 * @author by cjf on 2021/04/11.
 */
@Service
@DependsOn("applicationUtil")
public class ReportServiceImpl implements ReportService {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final Logger implog = LoggerFactory.getLogger("imp");
    private final Logger clklog = LoggerFactory.getLogger("clk");
    private final Logger other = LoggerFactory.getLogger("other");

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private SlotIndex slotIndex;
    @Resource
    private SlotDspIndex slotDspIndex;
    @Resource
    private ReportMapper reportMapper;
    @Resource
    private ChannelIndex channelIndex;
    @Resource
    private ErrWarningInfoService errWarningInfoService;
    @Resource
    private FeedbackMapper feedbackMapper;
    @Resource
    private CallbackMapper callbackMapper;

    @Value("${bid.user.count}")
    private Long USER_SHOW_COUNT;
    @Value("${bid.job.thread}")
    private Integer REPORT_SHOW_BUCKET;
    @Value("${spring.profiles.active}")
    private String active;

    private final static Pattern PATTERN = Pattern.compile("^[1-9][0-9]*$|^1\\.[0-9]+$|^[1-9][0-9]*\\.[0-9]+$");


    private final static Pattern SECOND_PATTERN = Pattern.compile("^\\d{10}$");


    private final static Pattern MSEC_PATTERN = Pattern.compile("^\\d{13}$");

    @Override
    public void handleEvent(ReportReq reportReq, HttpServletRequest request, Map<String, Object> header) throws UnsupportedEncodingException {
        // 打印到不同日志文件上
        matchLog(request,reportReq, header);
        LogData logData = getLogData(reportReq, request);
        checkRepeatReport(reportReq, logData, reportReq.getEvent());
        checkReportEvent(logData, header, reportReq.getEvent());
        String jsonData = JSON.toJSONString(logData);
        int indexMark = (reportReq.hashCode() & Integer.MAX_VALUE) % REPORT_SHOW_BUCKET;
        if (EventTypeEnum.IMP.equals(reportReq.getEvent())) {
            redis.opsForList().rightPush(RedisConstants.DATA_REPROT_SHOW + indexMark, jsonData);
        } else if (EventTypeEnum.CLICK.equals(reportReq.getEvent())) {
            redis.opsForList().rightPush(RedisConstants.DATA_REPROT_CLK + indexMark, jsonData);
        } else if (EventTypeEnum.WIN.equals(reportReq.getEvent())) {
            redis.opsForList().rightPush(RedisConstants.DATA_REPROT_WIN + indexMark, jsonData);
        } else {
            redis.opsForList().rightPush(RedisConstants.DATA_REPROT, jsonData);
        }

        // 过滤流量
        String key = logData.getSlotId() + "_" + logData.getDspSlotId();
        Slot slot = slotIndex.get(key);
        if (EventTypeEnum.IMP == reportReq.getEvent() && (slot != null && !slot.getIsTest())) {
            String switchUser = logData.getUserId() + logData.getDspId();
            // 设置用户创意竞价次数
            Long count = redis.opsForHash().increment(RedisConstants.USER_IMP_COUNT + StringUtil.hashModulo(switchUser,
                    SystemConstants.USER_IMP_COUNT_BUCKET), switchUser, 1);
            if (ObjectUtils.isNotEmpty(count) && count.equals(USER_SHOW_COUNT)) {
                redis.opsForSet().add(RedisConstants.USER_SWITCH +
                        StringUtil.hashModulo(switchUser, SystemConstants.USER_SWITCH_BUCKET), switchUser);
            }
        }
        if (EventTypeEnum.WIN.equals(reportReq.getEvent()) && StringUtils.hasText(reportReq.getRedirect())) {
            String url = URLDecoder.decode(reportReq.getRedirect(), "UTF-8");
            RequestServiceManager.notifyNurl(url);
        }
    }

    /**
     * 解密加密信息
     *
     * @param reportReq ReportReq
     * @param request   HttpServletRequest
     * @return LogData
     */
    private LogData getLogData(ReportReq reportReq, HttpServletRequest request) {
        String[] extData;
        String resData = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
        String extTemp = Objects.requireNonNull(AesUtil.decryptBase64(reportReq.getExt(), AesUtil.KEY));
        extData = extTemp.split("_#_", -1);
        String repIp = IpUtil.getIpAddr(request);
        return LogData.builder()
                .ts(reportReq.getTs())
                .tss(reportReq.getTss())
                .dx(reportReq.getDx())
                .dy(reportReq.getDy())
                .ux(reportReq.getUx())
                .uy(reportReq.getUy())
                .pdx(reportReq.getPdx())
                .pdy(reportReq.getPdy())
                .pux(reportReq.getPux())
                .puy(reportReq.getPuy())
                .dxOrig(reportReq.getDx())
                .dyOrig(reportReq.getDy())
                .uxOrig(reportReq.getUx())
                .uyOrig(reportReq.getUy())
                .impId(StringUtil.checkNull(extData[0]))
                .bidId(StringUtil.checkNull(extData[1]))
                .appId(StringUtil.checkInt(extData[2]))
                .appName(StringUtil.checkNull(extData[3]))
                .appBundle(StringUtil.checkNull(extData[4]))
                .appVer(StringUtil.checkNull(extData[5]))
                .lat(StringUtil.checkNull(extData[6]))
                .lon(StringUtil.checkNull(extData[7]))
                .region(StringUtil.checkNull(extData[8]))
                .city(StringUtil.checkNull(extData[9]))
                .ua(StringUtil.checkNull(extData[10]))
                .ip(StringUtil.checkNull(extData[11]))
                .devicetype(StringUtil.checkInt(extData[12]))
                .make(StringUtil.checkNull(extData[13]))
                .model(StringUtil.checkNull(extData[14]))
                .os(StringUtil.checkNull(extData[15]))
                .osv(StringUtil.checkNull(extData[16]))
                .h(StringUtil.checkPositiveNum(extData[17]))
                .w(StringUtil.checkPositiveNum(extData[18]))
                .sw(StringUtil.checkNum(reportReq.getSw()))
                .sh(StringUtil.checkNum(reportReq.getSh()))
                .ppi(StringUtil.checkPositiveNum(extData[21]))
                .dip(StringUtil.checkNull(extData[22]))
                .carrier(StringUtil.checkPositiveNum(extData[23]))
                .connectiontype(StringUtil.checkInt(extData[24]))
                .did(StringUtil.checkNull(extData[25]))
                .didmd5(StringUtil.checkNull(extData[26]))
                .oaid(StringUtil.checkNull(extData[27]))
                .oaidmd5(StringUtil.checkNull(extData[28]))
                .dpid(StringUtil.checkNull(extData[29]))
                .dpidmd5(StringUtil.checkNull(extData[30]))
                .mac(StringUtil.checkNull(extData[31]))
                .macmd5(StringUtil.checkNull(extData[32]))
                .idfa(StringUtil.checkNull(extData[33]))
                .idfamd5(StringUtil.checkNull(extData[34]))
                .caid(StringUtil.checkNull(extData[35]))
                .openudid(StringUtil.checkNull(extData[36]))
                .idfv(StringUtil.checkNull(extData[37]))
                .imsi(StringUtil.checkNull(extData[38]))
                .orientation(StringUtil.checkInt(extData[39]))
                .ssid(StringUtil.checkNull(extData[40]))
                .bssid(StringUtil.checkNull(extData[41]))
                .referer(StringUtil.checkNull(extData[42]))
                .serialno(StringUtil.checkNull(extData[43]))
                .syst(StringUtil.checkNull(extData[44]))
                .romv(StringUtil.checkNull(extData[45]))
                .channelId(StringUtil.checkInt(extData[46]))
                .dspId(StringUtil.checkInt(extData[47]))
                .slotId(StringUtil.checkInt(extData[48]))
                .dspSlotId(StringUtil.checkInt(extData[49]))
                .userId(StringUtil.checkNull(extData[50]))
                .bidPrice(StringUtil.checkInt(extData[51]) * 100)
                .basePrice(StringUtil.checkInt(extData[52]) * 100)
                .realBidPrice(StringUtil.checkInt(extData[53]) * 100)
                .timeKeyReq(StringUtil.checkNull(extData[54]))
                .winPrice(StringUtil.checkInt(extData[55]) * 100)
                .bidDspPrice(StringUtil.checkInt(extData[56]) * 100)
                .creativeId(StringUtil.checkInt(extData[57]))
                .appPkg(StringUtil.checkNull(extData[58]))
                .keyword(StringUtil.checkNull(extData[59]))
                .dspAppName(StringUtil.checkNull(extData[60]))
                .dpClkSmt(StringUtil.checkInt(extData[61]))
                .oppoChannel(StringUtil.checkNull(extData[62]))
                .md5(StringUtil.checkNull(extData[63]))
                .dauConfId(StringUtil.checkInt(extData[64]))
                .timeKeyRes(resData)
                .repIp(repIp)
                .extra1(reportReq.getSld())
                .build();
    }


    /**
     * 检查是否重复上报
     *
     * @param logData  上报数据
     * @param typeEnum 上报类型
     */
    private void checkRepeatReport(ReportReq req, LogData logData, EventTypeEnum typeEnum) {
        // @formatter:off
        switch (typeEnum) {
            case WIN:
                logData.setWinSmt(1);
                break;
            case IMP:
                logData.setImpSmt(1);
                break;
            case CLICK:
                logData.setClkSmt(1);
                break;
            case CLOSE:
                logData.setCloseSmt(1);
                break;
            case DP_START:
                logData.setDpstSmt(1);
                break;
            case DP_FAIL:
                logData.setDpfaSmt(1);
                break;
            case DOWN_START:
                logData.setAdsSmt(1);
                break;
            case DOWN_END:
                logData.setAdeSmt(1);
                break;
            case INSTALL_START:
                logData.setAisSmt(1);
                break;
            case INSTALL_END:
                logData.setAieSmt(1);
                break;
            case VIDEO_START:
                logData.setVstSmt(1);
                break;
            case VIDEO_END:
                logData.setVenSmt(1);
                break;
            case VIDEO_CLICK:
                logData.setVclkSmt(1);
                break;
            case VIDEO_CLOSE:
                logData.setVclsSmt(1);
                break;
            case VIDEO_SKIP:
                logData.setVskSmt(1);
                break;
            case VIDEO_MUTE:
                logData.setVmuSmt(1);
                break;
            case VIDEO_UNMUTE:
                logData.setVunmSmt(1);
                break;
            case VIDEO_PAUSE:
                logData.setVpaSmt(1);
                break;
            case VIDEO_REPLAY:
                logData.setVreSmt(1);
                break;
            case VIDEO_FULL:
                logData.setVfuSmt(1);
                break;
            case VIDEO_UNFULL:
                logData.setVunfSmt(1);
                break;
            case VIDEO_LOAD_SUCCESS:
                logData.setVlsSmt(1);
                break;
            case VIDEO_LOAD_FAIL:
                logData.setVlfSmt(1);
                break;
            case VIDEO_ONE_QUARTER:
                logData.setVoqSmt(1);
                break;
            case VIDEO_HALF:
                logData.setVhaSmt(1);
                break;
            case VIDEO_THREE_QUARTER:
                logData.setVtqSmt(1);
                break;
        }
        // @formatter:on
        if (StringUtils.hasText(req.getMt_dp())) {
            if ("0".equals(req.getMt_dp())) {
                logData.setDpsuSmt(1);
            } else {
                logData.setDpsuSmt(0);
            }
        }


        // 秒和毫秒转为正确样子
        String tss = null;
        if (req.getTs() != null && req.getTss() != null) {
            if (req.getTs().matches("\\d+")) {
                if (req.getTs().length() == 13) {
                    tss = req.getTs();
                    req.setTs(req.getTs().substring(0, 10));
                    if (req.getTss().matches("\\d+")) {
                        if (req.getTss().length() == 10) {
                            req.setTs(req.getTss());
                        }
                    }
                }
            }
            if (req.getTss().matches("\\d+")) {
                if (req.getTss().length() == 10) {
                    if (tss != null) {
                        req.setTss(tss);
                    } else {
                        req.setTss(req.getTss() + "000");
                    }
                }
            }
        }


        if (EventTypeEnum.IMP == typeEnum || EventTypeEnum.CLICK == typeEnum || EventTypeEnum.WIN == typeEnum || EventTypeEnum.DP_SUCC == typeEnum) {
            boolean check = false;
            long gapMinute = DateUtil.between(logData.getTimeKeyReq(), logData.getTimeKeyRes(), DateUnit.MINUTE);
            if (gapMinute > 90 && !"test".equals(active)) {
                log.warn("imp:{},type:{},gapMinute:{}", logData.getImpId(), typeEnum.getKey(), gapMinute);
            } else {
                if (!(EventTypeEnum.WIN == typeEnum)) {
                    check = redis.opsForHash().putIfAbsent(
                            RedisConstants.REPEAT_REPORT + StringUtil.hashModulo(typeEnum + logData.getImpId(), SystemConstants.REPEAT_REPORT_BUCKET),
                            typeEnum + logData.getImpId(), "1");
                } else {
                    logData.setUniWinSmt(1);
                }
            }

            if (check) {
                // 统计异常的宏替换
                WebCoorDefineRtb webCoorDefineRtb = WebCoorDefineRtb.builder()
                        .timeHour(logData.getTimeKeyRes().substring(0, logData.getTimeKeyRes().length() - 4))
                        .channelId(logData.getChannelId())
                        .dspId(logData.getDspId())
                        .slotId(logData.getSlotId())
                        .dspSlotId(logData.getDspSlotId())
                        .uniClkSmt(1)
                        .mark(0).build();
                // 判断是否有异常
                switch (typeEnum) {
                    case IMP:
                        boolean impAbnormal = abnormalNumber(webCoorDefineRtb, req);
                        matchFlow(logData);
                        logData.setUniImpSmt(1);
                        logData.setAuctionPrice(getDecodePrice(req, logData));
                        // 统计异常宏替换
                        if (impAbnormal) {
                            redis.opsForList().rightPush(RedisConstants.MACRO_SUBSTITUTION, JSON.toJSONString(webCoorDefineRtb));
                        }
                        break;
                    case CLICK:
                        logData.setUniClkSmt(1);
                        boolean clickAbnormal = abnormalNumber(webCoorDefineRtb, req);
                        // 统计异常宏替换
                        if (clickAbnormal) {
                            redis.opsForList().rightPush(RedisConstants.MACRO_SUBSTITUTION, JSON.toJSONString(webCoorDefineRtb));
                        }
                        boolean clkAbnormal = "0".equals(logData.getExtra1()) || "1".equals(logData.getExtra1())
                                || "2".equals(logData.getExtra1()) || "3".equals(logData.getExtra1())
                                || "6".equals(logData.getExtra1()) || "6".equals(logData.getExtra1());
                        redis.opsForList().rightPush(RedisConstants.CLK_BEHAVIOR, JSON.toJSONString(ClkBehavior.builder()
                                .timeHour(logData.getTimeKeyRes().substring(0, logData.getTimeKeyRes().length() - 4))
                                .channelId(logData.getChannelId())
                                .dspId(logData.getDspId())
                                .slotId(logData.getSlotId())
                                .dspSlotId(logData.getDspSlotId())
                                .clkSmt(1)
                                .regular("0".equals(logData.getExtra1()) ? 1 : 0)
                                .swipe("1".equals(logData.getExtra1()) ? 1 : 0)
                                .shake("2".equals(logData.getExtra1()) ? 1 : 0)
                                .customGestures("3".equals(logData.getExtra1()) ? 1 : 0)
                                .twist("5".equals(logData.getExtra1()) ? 1 : 0)
                                .erase("6".equals(logData.getExtra1()) ? 1 : 0)
                                .abnormal(clkAbnormal ? 0 : 1)
                                .build()));
                        break;
                    case DP_SUCC:
                        logData.setDpsuSmt(1);
                        break;
                }
                // 不把下面金额设置未空
                return;
            }
        }
        // 如果是重复上报，则将 IMP 里面的价格重置为0
        logData.setAuctionPrice(0);
        logData.setBidPrice(0);
        logData.setBasePrice(0);
        logData.setRealBidPrice(0);
        logData.setWinPrice(0);
        logData.setBidDspPrice(0);
        logData.setDpClkSmt(0);
    }

    // 返回 true 表示有异常计数入库     false表示没有异常不入库
    private boolean abnormalNumber(WebCoorDefineRtb webCoorDefineRtb, ReportReq req) {
        // 是否是展示
        boolean isImp = EventTypeEnum.IMP.equals(req.getEvent());

        boolean abnormal = false;

        if (!isImp) {
            if (!PATTERN.matcher(req.getDx()).matches()) {
                webCoorDefineRtb.setDownX(1);
                abnormal = true;
            } else if (!PATTERN.matcher(req.getDy()).matches()) {
                webCoorDefineRtb.setDownY(1);
                abnormal = true;
            } else if (!PATTERN.matcher(req.getUx()).matches()) {
                webCoorDefineRtb.setUpX(1);
                abnormal = true;
            } else if (!PATTERN.matcher(req.getUy()).matches()) {
                webCoorDefineRtb.setUpY(1);
                abnormal = true;
            }
        }

        if (!Pattern.compile("^(?!0$)\\d+$").matcher(req.getSw()).matches()) {
            webCoorDefineRtb.setSw(1);
            abnormal = true;
        } else if (!Pattern.compile("^(?!0$)\\d+$").matcher(req.getSh()).matches()) {
            webCoorDefineRtb.setSh(1);
            abnormal = true;
        } else if (!SECOND_PATTERN.matcher(req.getTs()).matches()) {
            webCoorDefineRtb.setTs(1);
            abnormal = true;
        } else if (!MSEC_PATTERN.matcher(req.getTss()).matches()) {
            webCoorDefineRtb.setTss(1);
            abnormal = true;
        }
        return abnormal;
    }

    /**
     * 解密个个媒体价格
     *
     * @param data 加密价格
     * @return 价格
     */
    private Integer getDecodePrice(ReportReq req, LogData data) {
        int price = 0;
        if (StringUtils.hasText(req.getAp()) && !"__AUCTION_PRICE__".equals(req.getAp())) {
            UserChannel userChannel = channelIndex.get(data.getChannelId());
            try {
                price = Integer.parseInt(Objects.requireNonNull(AesUtil.decryptHex(req.getAp(), userChannel.getEkey()))) * 100;
            } catch (Exception e) {

            }
        } else {
            log.info("default price:{},slotId:{}", data.getRealBidPrice(), data.getSlotId());
            price = data.getRealBidPrice();
        }
        return price;
    }

    /**
     * 流量限制验证
     *
     * @param logData LogData
     */
    private void matchFlow(LogData logData) {
        String key = logData.getSlotId() + "_" + logData.getDspSlotId();
        Slot slot = slotIndex.get(key);
        if (ObjectUtils.isEmpty(slot)) {
            return;
        }

        Long flowImpCount = redis.opsForHash().increment(RedisConstants.SLOT_FLOW, key, 1);
        Long flowImpCountTotal = redis.opsForHash().increment(RedisConstants.SLOT_FLOW_TOTAL, key, 1);
        if ((slot.getFlowSize() <= flowImpCount) || (slot.getFlowSizeTotal() <= flowImpCountTotal)) {
            // 通过 redis 订阅刷新
            redis.convertAndSend(RedisConstants.SLOT_SWITCH_TOPIC, key + "_1");
            log.info("广告位：{},流量已达量:{},{}", key, flowImpCount, flowImpCountTotal);
        }


        // 统计DSP广告位“展示数”到redis中。
        SlotDspRule slotDspRule = slotDspIndex.get(logData.getDspSlotId());
        if (slotDspRule != null && slotDspRule.getFlowType() == 1) {
            Long dspSloCountTotal = redis.opsForHash().increment(RedisConstants.SLOT_DSP_TOTAL, slotDspRule.getDspSlotId().toString(), 1);
            if (slotDspRule.getFlowSize() <= dspSloCountTotal) {
                // 通过 redis 订阅刷新
                redis.convertAndSend(RedisConstants.SLOT_DSP_SWITCH_TOPIC, slotDspRule.getDspSlotId() + "_1");
                log.info("DSP广告位：{},流量已达量:{}", slotDspRule.getDspSlotId(), dspSloCountTotal);
            }
        }
    }

    /**
     * 打印到不同日志文件上
     *
     * @param request
     * @param reportReq ReportReq
     */
    private void matchLog(HttpServletRequest request, ReportReq reportReq, Map<String, Object> header) {
        header.remove("host");
        String headerJson = JSON.toJSONString(header);
        switch (reportReq.getEvent()) {
            case IMP:
                implog.info("imp-->{},header:{}", JSON.toJSONString(reportReq), headerJson);
                break;
            case CLICK:
                clklog.info("clk-->{},header:{}", JSON.toJSONString(reportReq), headerJson);
                break;
            default:
                other.info("other-->{},header:{}", JSON.toJSONString(reportReq), headerJson);
        }

        if (StringUtils.hasText(headerJson)) {
            if (headerJson.contains(".com")
                    || headerJson.contains("com.")
                    || headerJson.contains("domain")
                    || headerJson.contains(".cn")
                    || headerJson.contains("cn.")) {
                other.info("domain slotId:{}", reportReq.getS());
                redis.opsForHash().putIfAbsent(RedisConstants.SLOT_HEADER_DATE, reportReq.getS().split("[_]")[0], "监测上报携带包名header " + headerJson);
            }
        }
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            String cookie = JSON.toJSONString(cookies);
            if (cookie.contains(".com")
                    || cookie.contains("com.")
                    || cookie.contains("domain")
                    || cookie.contains(".cn")
                    || cookie.contains("cn.")) {
                other.info("domain slotId:{}", reportReq.getS());
                redis.opsForHash().putIfAbsent(RedisConstants.SLOT_HEADER_DATE, reportReq.getS().split("[_]")[0],"监测上报携带包名cookie " + cookie);
            }
        }
    }

    /**
     * 检查上报行为是否合理
     *
     * @param logData LogData
     * @param header  header
     * @param event   EventTypeEnum
     */
    private void checkReportEvent(LogData logData, Map<String, Object> header, EventTypeEnum event) {
        errWarningInfoService.checkUaError(logData, header, event);
    }

    /**
     * 添加报表数据
     *
     * @param datas LogData
     */
    @Override
    @Transactional
    public void addReport(List<LogData> datas) {
        reportMapper.addLogReport(datas);
        reportMapper.addBaseReport(datas, DateUtil.format(new Date(), DatePatternExpand.NORM_DATETIME_PATTERN));
    }


    @Override
    @Transactional
    public void addBaseReport(List<LogData> datas) {
        String createTime = DateUtil.format(new Date(), DatePatternExpand.NORM_DATETIME_PATTERN);
        reportMapper.addBaseReport(datas, createTime);
    }

    @Override
    @Transactional
    public void addUserInfo(List<CounterUserInfo> datas) {
        String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
        reportMapper.addUserInfo(datas, date);
    }

    @Override
    public void addChannelRealReqReport(List<LogData> datas) {
        reportMapper.addChannelRealResReport(datas);
    }

    @Override
    @Transactional
    public void addClkReport(List<LogData> datas) {
        reportMapper.addClkReport(datas);
    }

    @Override
    @Transactional
    public void addClkBehavior(List<ClkBehavior> datas) {
        reportMapper.addClkBehavior(datas);
    }

    @Override
    public void addReportRule(List<ReportRule> reportRules) {
        reportMapper.addReportRule(reportRules);
    }

    @Override
    public void addFeedback(List<CpaLogData> datas) {
        feedbackMapper.addLogFeedback(datas);
        feedbackMapper.addLogFeedbackDay(datas);
        feedbackMapper.addReport(datas);
    }

    @Override
    public void addCallback(List<CpaLogData> datas) {
        callbackMapper.addLogCallback(datas);
        callbackMapper.addReport(datas);
    }

}
