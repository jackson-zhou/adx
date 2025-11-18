package com.dezhong.adx.rtb.manager.luoying;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.luoying.enums.LuoYingCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.luoying.enums.LuoYingConnectionTypeEnum;
import com.dezhong.adx.rtb.manager.luoying.enums.LuoYingMacroTypeEnum;
import com.dezhong.adx.rtb.manager.luoying.enums.LuoYingOsTypeEnum;
import com.dezhong.adx.rtb.manager.luoying.req.LuoYingReq;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingAppReq;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingDeviceRes;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingMediaReq;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingNetworkRes;
import com.dezhong.adx.rtb.manager.luoying.res.LuoYingRes;
import com.dezhong.adx.rtb.manager.luoying.res.bean.LuoYingAdsRes;
import com.dezhong.adx.rtb.manager.luoying.res.bean.LuoYingVideoRes;
import com.dezhong.adx.rtb.manager.luoying.res.bean.LuoYingVideoTrackingRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * @author by szl on 2024/3/11 15:31.
 */
@Component
public class LuoYingParamAdapter extends BasicParamAdapter<LuoYingReq, LuoYingRes> {

    @Override
    public LuoYingReq getRequest(BidRequest bidRequest, Slot slot) {
        if (!StringUtils.hasText(slot.getDspSlotExt())) {
            return null;
        }
        LuoYingConfig luoYingConfig = JSON.parseObject(slot.getDspSlotExt(), LuoYingConfig.class);
        LuoYingReq luoYingReq = LuoYingReq.builder().apiv("10.0").time("350").media(setMedia(slot, luoYingConfig)).app(setApp(bidRequest.getApp())).device(setDevice(bidRequest.getDevice())).network(setNetwork(bidRequest.getDevice())).build();

        if (slot.getDspSettlementType().equals(0)) {
            luoYingReq.setType("1");
        } else if (slot.getDspSettlementType().equals(1)) {
            luoYingReq.setType("0");
        } else {
            luoYingReq.setType("2");
        }

        for (Imp imp : bidRequest.getImp()) {
            if (imp.getBidfloor() > 0) {
                luoYingReq.setPrice(imp.getBidfloor().floatValue() + imp.getRofit().floatValue());
            }

            luoYingReq.setBidfloor(imp.getBidfloor());
            luoYingReq.setRofit(imp.getRofit());
            luoYingReq.setImpid(imp.getId());
            luoYingReq.setTagid(imp.getTagid());
            return luoYingReq;
        }
        return null;
    }

    /**
     * 手动设置 network 实体
     *
     * @param device Device
     * @return LuoYingNetworkRes
     */
    private LuoYingNetworkRes setNetwork(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return LuoYingNetworkRes.builder().connect_type(LuoYingConnectionTypeEnum.match(device.getConnectiontype())).ip(device.getIp()).build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return LuoYingDeviceRes
     */
    private LuoYingDeviceRes setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return LuoYingDeviceRes.builder().imei(device.getDid()).idfa(device.getIdfa()).oid(device.getOpenudid()).a_id(device.getDpid()).oaid(device.getOaid()).imsi(StringUtils.hasText(device.getImsi()) ? device.getImsi() : LuoYingCarrierTypeReqEnum.match(device.getCarrier())).mac(device.getMac()).model(device.getModel()).brand(device.getMake()).vendor(device.getMake()).os(LuoYingOsTypeEnum.match(device.getOs())).os_v(device.getOsv()).sw(device.getW()).sh(device.getH()).ua(device.getUa()).dpi(device.getPpi()).scmd(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().toString() : null).lat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00").lon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00").boot_mark(device.getBootmark()).update_time(device.getUpdatemark()).appstore_vername(device.getAppstore_ver()).hmscore(device.getHmscore()).caid(device.getCaid()).caid_version(device.getCaid_version()).start_time(device.getDevice_start_sec()).update_time(device.getSystem_update_sec()).disk_total(ObjectUtil.isNotEmpty(device.getDisk_total()) ? String.valueOf(device.getDisk_total()) : null).mem_total(ObjectUtil.isNotEmpty(device.getMem_total()) ? String.valueOf(device.getMem_total()) : null).device_name_md5(device.getDevice_name_md5()).country(device.getCountry()).language(device.getLanguage()).time_zone(device.getTime_zone()).cpu_num(ObjectUtil.isNotEmpty(device.getCpu_num()) ? String.valueOf(device.getCpu_num()) : null).build();
        }
        return null;
    }

    /**
     * 手动设置 app 实体
     *
     * @param app App
     * @return LuoYingAppReq
     */
    private LuoYingAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return LuoYingAppReq.builder().bundle(app.getBundle()).app_name(app.getName()).app_version(app.getVer()).dpt(1).build();
        }
        return null;
    }

    /**
     * 手动设置 Media 实体
     *
     * @param slot   Slot
     * @param config LuoYingConfig
     * @return LuoYingMediaReq
     */
    private LuoYingMediaReq setMedia(Slot slot, LuoYingConfig config) {
        if (ObjectUtil.isNotEmpty(slot) && ObjectUtil.isNotEmpty(config)) {
            LuoYingMediaReq luoYingMediaReq = LuoYingMediaReq.builder().m_id(config.getM_id()).adid(slot.getDspSlotCode()).width(config.getW()).height(config.getH()).build();

            if (slot.getDspSlotTypeId().equals(1)) {
                luoYingMediaReq.setAdt(1);
            } else if (slot.getDspSlotTypeId().equals(2)) {
                luoYingMediaReq.setAdt(3);
            } else if (slot.getDspSlotTypeId().equals(3)) {
                luoYingMediaReq.setAdt(2);
            } else if (slot.getDspSlotTypeId().equals(4)) {
                luoYingMediaReq.setAdt(7);
            } else {
                luoYingMediaReq.setAdt(6);
            }

            return luoYingMediaReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(LuoYingReq req, LuoYingRes res, BidRequest bidRequest, Slot slot) {
        LuoYingAdsRes ad = res.getAds().get(0);
        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder().id(bidRequest.getId()).bidid(getBidId()).impid(req.getImpid()).tagid(req.getTagid()).slot(slot).rofit(req.getRofit()).bidPrice(req.getBidfloor()).basePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice().intValue() : 0).nurl(ad.getWurl()).build();

        Creative creative = Creative.builder().clickUrl(ad.getCurl()).deeplink(ad.getDpk()).title(ad.getTitle()).textDesc(ad.getText()).width(StringUtils.hasText(ad.getW()) ? Integer.parseInt(ad.getW()) : null).height(StringUtils.hasText(ad.getH()) ? Integer.parseInt(ad.getH()) : null).appPkg(ad.getPack()).appName(ad.getAppName()).build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, relativeToY(ad.getImpt()), LuoYingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, relativeToY(ad.getClickt()), LuoYingMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(ad.getSurl())) {
            imgs.add(ad.getSurl());
        }
        if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            LuoYingVideoRes videoRes = ad.getVideo();
            creative.setVideoUrl(videoRes.getVurl());
            creative.setDuration(videoRes.getVtime());

            if (ObjectUtil.isNotEmpty(videoRes.getVideoTracking())) {
                LuoYingVideoTrackingRes videoTrackingRes = videoRes.getVideoTracking();
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, relativeToY(videoTrackingRes.getStart()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, relativeToY(videoTrackingRes.getEnd()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, relativeToY(videoTrackingRes.getClose()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, relativeToY(videoTrackingRes.getFull()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, relativeToY(videoTrackingRes.getSkip()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, relativeToY(videoTrackingRes.getMute()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, relativeToY(videoTrackingRes.getCancelMute()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, relativeToY(videoTrackingRes.getSuspend()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, relativeToY(videoTrackingRes.getCancelSuspend()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, relativeToY(videoTrackingRes.getFirstQuartile()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, relativeToY(videoTrackingRes.getMidPoint()), LuoYingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, relativeToY(videoTrackingRes.getThirdQuartile()), LuoYingMacroTypeEnum.mappingResult()));
            }

        }

        //判断是否下载类
        if (StringUtils.hasText(creative.getAppPkg())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, relativeToY(ad.getSdown()), LuoYingMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, relativeToY(ad.getEdown()), LuoYingMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, relativeToY(ad.getSist()), LuoYingMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, relativeToY(ad.getEist()), LuoYingMacroTypeEnum.mappingResult()));
        }
        //判断是否唤起连接
        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, relativeToY(ad.getSapp()), LuoYingMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private List<String> relativeToY(List<String> urls) {
        List<String> newUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)) {
            urls.forEach(url -> {
                newUrls.add(url.replace("__DOWN_Y__", String.valueOf(new Random().nextInt(845) + 1)));
                newUrls.add(url.replace("__UP_Y__", String.valueOf(new Random().nextInt(845) + 1)));
            });
        }
        return newUrls;
    }
}
