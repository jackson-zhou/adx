package com.dezhong.adx.rtb.manager.didi;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.didi.protobuf.DidiRtb;
import com.dezhong.adx.rtb.manager.didi.req.DiDiGetuiReq;
import com.dezhong.adx.rtb.manager.didi.res.DiDiGetuiRes;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @author by cjf on 2021/08/10.
 */
@Slf4j
@Component
public class DidiParamAdapter extends BasicParamAdapter<BasicBidRequest, DidiRtb.Bid> {
    @Resource
    private StringRedisTemplate redis;
    private static final Map<String, List<String>> GETUI_TASK_LIST;
    private static final String GETUI_DMP_URL;
    public static Boolean DMP_SWITCH;

    static {
        DMP_SWITCH = true;
        GETUI_TASK_LIST = new HashMap<>();
        GETUI_TASK_LIST.put("ddgj_shidai", Arrays.asList("GT_DD_oaidmd5_SY1", "GT_DD_oaidmd5_SY2", "GT_DD_imeimd5_SY1", "GT_DD_imeimd5_SY2",
                "GT_dd_imeioaid7_act", "GT_dd_imeioaid1yract", "GT_dd_imeioaid_1ycl"
                , "GT_dd_imeimd5_XFL1", "GT_dd_imeimd5_XFL2", "GT_dd_imeimd5_XFL3", "GT_dd_imeimd5_XFL4", "GT_dd_imeimd5_XFL5"));
        GETUI_DMP_URL = "http://dmp-bullet.getui.com/user/tasklist";
    }

    @Override
    public BasicBidRequest getRequest(BidRequest bidRequest, Slot slot) {
        Device device = bidRequest.getDevice();
        String imeimd5 = "";
        String oaid = "";
        // 如果 oaid 为空
        if (!StringUtils.hasText(device.getOaid())) {
            if (StringUtils.hasText(device.getDid())) {
                imeimd5 = DigestUtils.md5DigestAsHex(device.getDid().toUpperCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
            }
            if (StringUtils.hasText(device.getDidmd5()) && !StringUtils.hasText(imeimd5)) {
                imeimd5 = device.getDidmd5();
            }
        } else {
            oaid = device.getOaid();
        }

        if (checkParam(device, bidRequest) && !slot.getIsTest()) {
            return null;
        }
        BasicBidRequest diDiReq = new BasicBidRequest();
        DidiRtb.BidRequest.Builder req = DidiRtb.BidRequest.newBuilder();
        req.setApp(DidiRtb.App.newBuilder()
                .setName(bidRequest.getApp().getName())
                .setBundle(bidRequest.getApp().getBundle())
                .setVersion(StringUtils.hasText(bidRequest.getApp().getVer()) ? bidRequest.getApp().getVer() : "1.0.0")
                .build());
        req.setDevice(DidiRtb.Device.newBuilder()
                .setDeviceType(DidiMatchObject.matchDeviceType(device.getDevicetype()))
                .setUa(device.getUa())
                .setGeo(DidiRtb.Geo.newBuilder()
                        .setLatitude(device.getGeo().getLat() != null ? device.getGeo().getLat().floatValue() : 0F)
                        .setLongitude(device.getGeo().getLon() != null ? device.getGeo().getLon().floatValue() : 0F)
                        .build())
                .setIp(device.getIp())
                .setOs(DidiMatchObject.matchOs(device.getOs()))
                .setOsVersion(device.getOsv())
                .setBrand(DidiMatchObject.matchMake(device.getMake()))
                .setModel(device.getModel())
                .setConnectionType(DidiMatchObject.matchConnectionType(device.getConnectiontype()))
                .setCarrier(DidiMatchObject.matchCarrier(device.getCarrier()))
                .setIdfa(!StringUtils.hasText(device.getIdfa()) ? "" : device.getIdfa())
                .setImei(!StringUtils.hasText(imeimd5) ? "" : imeimd5.toUpperCase(Locale.ROOT))
                .setOaid(oaid)
                .setCaid2(!StringUtils.hasText(device.getCaid()) ? "" : device.getCaid())
                .setCaid2Ver(!StringUtils.hasText(device.getCaid_version()) ? "" : device.getCaid_version())
                .build());
        //req.setExt(DidiRtb.BidRequestExt.newBuilder()
        //        .addAllAppBundle(orienPackageName(bidRequest.getUserIdMd5()))
        //        .build());
        for (Imp imp : bidRequest.getImp()) {
            // 没带价格不请求滴滴
            if ((imp.getBidfloor() == 0 || imp.getRofit() == 0) && !slot.getIsTest()) {
                continue;
            }
            req.setId(imp.getId());
            req.setImpression(DidiRtb.Impression.newBuilder()
                    .setFloorPrice(imp.getBidfloor() + imp.getRofit())
                    .setSlotId(slot.getSlotId().toString())
                    .addAllTemplates(Collections.singleton(slot.getDspSlotCode()))
                    .addAllPretargetingIds(dmpOrien(device, imeimd5))
                    .build());
            diDiReq.setPdFormat(req);
            diDiReq.setRofit(imp.getRofit());
            diDiReq.setBidfloor(imp.getBidfloor());
            diDiReq.setImpid(imp.getId());
            return diDiReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(BasicBidRequest didiReq, DidiRtb.Bid bid, BidRequest bidRequest, Slot slot) {

        List<Track> tracking = new ArrayList<>();
        DidiRtb.Creative bidCreative = bid.getCreative();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .crid(bid.getCreativeId())
                .rofit(didiReq.getRofit())
                .bidPrice(didiReq.getBidfloor())
                .basePrice(bid.getPrice())
                .impid(didiReq.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();
        String link;
        if (OsTypeEnum.ANDROID.equals(bidRequest.getDevice().getOs())) {
            link = StringUtils.hasText(bidCreative.getDeeplinkUrl()) ? bidCreative.getDeeplinkUrl() : bidCreative.getUniversalUrl();
        } else {
            link = StringUtils.hasText(bidCreative.getUniversalUrl()) ? bidCreative.getUniversalUrl() : bidCreative.getDeeplinkUrl();
        }
        Creative creative = Creative.builder()
                .deeplink(link)
                .clickUrl(bidCreative.getLandingUrl())
                .title(bidCreative.getTitle())
                .textDesc(bidCreative.getContent())
                .logoSource(bidCreative.getLogoName())
                .logoUrl(bidCreative.getLogoUrl())
                .mini_program_id(bidCreative.getMiniProgramId())
                .mini_program_path(bidCreative.getMiniProgramPath())
                .build();
        bidResponse.setNurl(bid.getWinUrl());
        tracking.add(macroSubstitution(EventTypeEnum.IMP, bid.getImpressionTrackingUrlList()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, bid.getClickTrackingUrlList()));
        if (StringUtils.hasText(link)) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_START, null));
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, null));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, null));
        }

        // 判断是否是下载类
        if (!CollectionUtils.isEmpty(bidCreative.getActionTypeList()) && bidCreative.getActionTypeList().contains(3)) {
            creative.setAppPkg(bidCreative.getPackageName());
            creative.setAppName(bidCreative.getAppName());
            creative.setAppVersionName(bidCreative.getAppVer());
            creative.setAppPublisher(bidCreative.getDeveloperName());
            creative.setAppUserRights(bidCreative.getAppPermission());
            creative.setAppPrivacyAgreement(bidCreative.getAppPrivacyUrl());
            creative.setClickUrl(bidCreative.getDownloadUrl());
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, null));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, null));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, null));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, null));
        }

        // 设置视频回调
        if (ObjectUtils.isNotEmpty(bidCreative.getVideoUrl())) {
            creative.setVideoUrl(bidCreative.getVideoUrl());
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, null));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, null));
        }

        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        if (StringUtils.hasText(bidCreative.getImageUrl())) {
            imgs.add(bidCreative.getImageUrl());
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    /**
     * 个推 DMP 定向
     *
     * @return taskid
     */
    private List<String> dmpOrien(Device device, String imeiMd5) {
        if (!DMP_SWITCH) {
            return new ArrayList<>();
        }
        String oaidMd5 = !StringUtils.hasText(device.getOaid()) ? "" : DigestUtils.md5DigestAsHex(device.getOaid().toUpperCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
        String idfaMd5 = !StringUtils.hasText(device.getIdfa()) ? "" : DigestUtils.md5DigestAsHex(device.getIdfa().toUpperCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
        String macMd5 = !StringUtils.hasText(device.getMac()) ? "" : DigestUtils.md5DigestAsHex(device.getMac().toUpperCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
        String androidIdMD5 = !StringUtils.hasText(device.getDpid()) ? "" : DigestUtils.md5DigestAsHex(device.getDpid().toUpperCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
        DiDiGetuiReq diDiGetuiReq = DiDiGetuiReq.builder()
                .os(device.getOs().getIndex())
                .imeiMD5(imeiMd5)
                .oaid(device.getOaid())
                .oaidMD5(oaidMd5)
                .idfa(device.getIdfa())
                .idfaMD5(idfaMd5)
                .macMD5(macMd5)
                .androidId(device.getDpid())
                .androidIdMD5(androidIdMD5)
                .projectTaskList(GETUI_TASK_LIST)
                .build();
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        header.put("Accept", "application/vnd.dmp.v2+json");
        header.put("Authorization", "Bearer " + SystemMemory.GETUI_TOKEN);
        String content = NetUtil.httpPost(null, GETUI_DMP_URL, diDiGetuiReq, header);
        if (StringUtils.hasText(content)) {
            DiDiGetuiRes getuiRes = JSON.parseObject(content, DiDiGetuiRes.class);
            if ("0".equals(getuiRes.getCode()) && !CollectionUtils.isEmpty(getuiRes.getData())) {
                for (List<String> value : getuiRes.getData().values()) {
                    return SystemMemory.getDidiDmpMap(value);
                }
            } else if (!"0".equals(getuiRes.getCode())) {
                if ("接入方查询超过日限".equals(getuiRes.getMsg())) {
                    DMP_SWITCH = false;
                }
                log.error("getui task error:{}", content);
            }
        }
        return new ArrayList<>();
    }

    private boolean checkParam(Device device, BidRequest bidRequest) {
        boolean flag;
        flag = StringUtil.isEmpty(device.getModel())
                || StringUtil.isEmpty(device.getMake())
                || StringUtil.isEmpty(device.getIp())
                || StringUtil.isEmpty(device.getOsv())
                || StringUtil.isEmpty(bidRequest.getApp().getBundle())
                || StringUtil.isEmpty(bidRequest.getApp().getName());
        if (flag) {
            return flag;
        }

        //flag = redis.opsForHash().hasKey(RedisConstants.USER_BLACK_DIDI + StringUtil.hashModulo(bidRequest.getUserId(), SystemConstants.USER_BLACK_DIDI_BUCKET), bidRequest.getUserId());
        return flag;
    }

}
