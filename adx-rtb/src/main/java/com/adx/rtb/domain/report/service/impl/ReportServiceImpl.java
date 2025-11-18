package com.adx.rtb.domain.report.service.impl;

import com.adx.rtb.api.report.dto.ReportRequest;
import com.adx.rtb.constant.RedisConstants;
import com.adx.rtb.constant.SystemConstants;
import com.adx.rtb.constant.enums.EventTypeEnum;
import com.adx.rtb.domain.report.model.LogData;
import com.adx.rtb.domain.report.service.ReportService;
import com.adx.rtb.util.AesUtil;
import com.adx.rtb.util.IpUtil;
import com.adx.rtb.util.StringUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * 事件上报服务实现
 * 迁移自旧代码的 ReportServiceImpl
 */
@Slf4j
@Service
public class ReportServiceImpl implements ReportService {

    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
    private static final Pattern SECOND_PATTERN = Pattern.compile("^\\d{10}$");
    private static final Pattern MSEC_PATTERN = Pattern.compile("^\\d{13}$");

    private final StringRedisTemplate redis;
    private final ObjectMapper objectMapper;

    @Value("${bid.job.thread:100}")
    private Integer REPORT_SHOW_BUCKET;

    public ReportServiceImpl(StringRedisTemplate redis, ObjectMapper objectMapper) {
        this.redis = redis;
        this.objectMapper = objectMapper;
    }

    @Override
    public void handleEvent(ReportRequest reportReq, HttpServletRequest request, Map<String, Object> header) throws UnsupportedEncodingException {
        try {
            // 构建LogData
            LogData logData = getLogData(reportReq, request);
            
            // 检查重复上报
            checkRepeatReport(reportReq, logData, reportReq.getEvent());
            
            // 序列化为JSON
            String jsonData = objectMapper.writeValueAsString(logData);
            
            // 根据事件类型写入不同的Redis队列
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

            // 处理WIN事件的回调
            if (EventTypeEnum.WIN.equals(reportReq.getEvent()) && StringUtils.hasText(reportReq.getRedirect())) {
                try {
                    String url = URLDecoder.decode(reportReq.getRedirect(), "UTF-8");
                    // TODO: 调用RequestServiceManager.notifyNurl(url);
                    log.debug("WIN event callback URL: {}", url);
                } catch (Exception e) {
                    log.warn("Failed to decode WIN callback URL", e);
                }
            }
        } catch (Exception e) {
            log.error("handleEvent error: {}", e.getMessage(), e);
            throw new RuntimeException("处理事件上报失败", e);
        }
    }

    /**
     * 解密加密信息并构建LogData
     */
    private LogData getLogData(ReportRequest reportReq, HttpServletRequest request) {
        String[] extData;
        String resData = LocalDateTime.now().format(DATETIME_FORMATTER);
        String extTemp = AesUtil.decryptBase64(reportReq.getExt(), AesUtil.KEY);
        if (extTemp == null) {
            throw new RuntimeException("解密ext失败");
        }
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
                .impId(StringUtil.checkNull(extData.length > 0 ? extData[0] : null))
                .bidId(StringUtil.checkNull(extData.length > 1 ? extData[1] : null))
                .appId(StringUtil.checkInt(extData.length > 2 ? extData[2] : null))
                .appName(StringUtil.checkNull(extData.length > 3 ? extData[3] : null))
                .appBundle(StringUtil.checkNull(extData.length > 4 ? extData[4] : null))
                .appVer(StringUtil.checkNull(extData.length > 5 ? extData[5] : null))
                .lat(StringUtil.checkNull(extData.length > 6 ? extData[6] : null))
                .lon(StringUtil.checkNull(extData.length > 7 ? extData[7] : null))
                .region(StringUtil.checkNull(extData.length > 8 ? extData[8] : null))
                .city(StringUtil.checkNull(extData.length > 9 ? extData[9] : null))
                .ua(StringUtil.checkNull(extData.length > 10 ? extData[10] : null))
                .ip(StringUtil.checkNull(extData.length > 11 ? extData[11] : null))
                .devicetype(StringUtil.checkInt(extData.length > 12 ? extData[12] : null))
                .make(StringUtil.checkNull(extData.length > 13 ? extData[13] : null))
                .model(StringUtil.checkNull(extData.length > 14 ? extData[14] : null))
                .os(StringUtil.checkNull(extData.length > 15 ? extData[15] : null))
                .osv(StringUtil.checkNull(extData.length > 16 ? extData[16] : null))
                .h(StringUtil.checkPositiveNum(extData.length > 17 ? extData[17] : null))
                .w(StringUtil.checkPositiveNum(extData.length > 18 ? extData[18] : null))
                .sw(StringUtil.checkNum(reportReq.getSw()))
                .sh(StringUtil.checkNum(reportReq.getSh()))
                .carrier(StringUtil.checkPositiveNum(extData.length > 23 ? extData[23] : null))
                .connectiontype(StringUtil.checkInt(extData.length > 24 ? extData[24] : null))
                .did(StringUtil.checkNull(extData.length > 25 ? extData[25] : null))
                .didmd5(StringUtil.checkNull(extData.length > 26 ? extData[26] : null))
                .oaid(StringUtil.checkNull(extData.length > 27 ? extData[27] : null))
                .oaidmd5(StringUtil.checkNull(extData.length > 28 ? extData[28] : null))
                .dpid(StringUtil.checkNull(extData.length > 29 ? extData[29] : null))
                .dpidmd5(StringUtil.checkNull(extData.length > 30 ? extData[30] : null))
                .mac(StringUtil.checkNull(extData.length > 31 ? extData[31] : null))
                .macmd5(StringUtil.checkNull(extData.length > 32 ? extData[32] : null))
                .idfa(StringUtil.checkNull(extData.length > 33 ? extData[33] : null))
                .idfamd5(StringUtil.checkNull(extData.length > 34 ? extData[34] : null))
                .orientation(StringUtil.checkInt(extData.length > 39 ? extData[39] : null))
                .channelId(StringUtil.checkInt(extData.length > 46 ? extData[46] : null))
                .dspId(StringUtil.checkInt(extData.length > 47 ? extData[47] : null))
                .slotId(StringUtil.checkInt(extData.length > 48 ? extData[48] : null))
                .dspSlotId(StringUtil.checkInt(extData.length > 49 ? extData[49] : null))
                .userId(StringUtil.checkNull(extData.length > 50 ? extData[50] : null))
                .bidPrice(StringUtil.checkInt(extData.length > 51 ? extData[51] : null) * 100)
                .basePrice(StringUtil.checkInt(extData.length > 52 ? extData[52] : null) * 100)
                .realBidPrice(StringUtil.checkInt(extData.length > 53 ? extData[53] : null) * 100)
                .timeKeyReq(StringUtil.checkNull(extData.length > 54 ? extData[54] : null))
                .winPrice(StringUtil.checkInt(extData.length > 55 ? extData[55] : null) * 100)
                .bidDspPrice(StringUtil.checkInt(extData.length > 56 ? extData[56] : null) * 100)
                .creativeId(StringUtil.checkInt(extData.length > 57 ? extData[57] : null))
                .timeKeyRes(resData)
                .repIp(repIp)
                .extra1(reportReq.getSld())
                .build();
    }

    /**
     * 检查是否重复上报并设置事件统计
     */
    private void checkRepeatReport(ReportRequest req, LogData logData, EventTypeEnum typeEnum) {
        // 设置事件统计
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
            case DP_SUCC:
                logData.setDpsuSmt(1);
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

        // 处理美图专用的上报
        if (StringUtils.hasText(req.getMt_dp())) {
            if ("0".equals(req.getMt_dp())) {
                logData.setDpsuSmt(1);
            } else {
                logData.setDpsuSmt(0);
            }
        }

        // 检查重复上报（仅对IMP、CLICK、WIN、DP_SUCC事件）
        if (typeEnum == EventTypeEnum.IMP || typeEnum == EventTypeEnum.CLICK 
                || typeEnum == EventTypeEnum.WIN || typeEnum == EventTypeEnum.DP_SUCC) {
            if (typeEnum != EventTypeEnum.WIN) {
                String key = typeEnum.getKey() + logData.getImpId();
                boolean isNew = redis.opsForHash().putIfAbsent(
                        RedisConstants.REPEAT_REPORT + StringUtil.hashModulo(key, SystemConstants.USER_IMP_COUNT_BUCKET),
                        key, "1");
                if (!isNew) {
                    // 重复上报，重置价格
                    logData.setAuctionPrice(0);
                    logData.setBidPrice(0);
                    logData.setBasePrice(0);
                    logData.setRealBidPrice(0);
                    logData.setWinPrice(0);
                    logData.setBidDspPrice(0);
                }
            } else {
                logData.setWinSmt(1);
            }
        }
    }

    @Override
    public void addReport(List<LogData> datas) {
        // TODO: 实现批量添加报表数据到数据库
        log.info("addReport: {} records", datas != null ? datas.size() : 0);
    }
}

