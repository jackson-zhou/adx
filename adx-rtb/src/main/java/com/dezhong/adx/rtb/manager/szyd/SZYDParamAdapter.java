package com.dezhong.adx.rtb.manager.szyd;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.szyd.enums.*;
import com.dezhong.adx.rtb.manager.szyd.req.SZYDReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDAppReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDDeviceReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDGeoReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDImpReq;
import com.dezhong.adx.rtb.manager.szyd.res.SZYDRes;
import com.dezhong.adx.rtb.manager.szyd.res.bean.SZYDAdmRes;
import com.dezhong.adx.rtb.manager.szyd.res.bean.SZYDBidRes;
import com.dezhong.adx.rtb.manager.szyd.res.bean.SZYDTrackingRes;
import com.dezhong.adx.rtb.manager.szyd.res.bean.SZYDVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2024/1/3 10:27.
 */
@Component
public class SZYDParamAdapter extends BasicParamAdapter<SZYDReq, SZYDRes> {
    public SZYDParamAdapter() {mappingResult = SZYDMacroTypeEnum.mappingResult();}

    @Override
    public SZYDReq getRequest(BidRequest bidRequest, Slot slot) {
        SZYDReq szydReq = SZYDReq.builder()
                .token(slot.getDspSlotExt())
                .id(getBidId())
                .app(setApp(bidRequest.getApp()))
                .device(setDevice(bidRequest.getDevice(), bidRequest.getUser()))
                .build();

        for (Imp imp : bidRequest.getImp()) {
            szydReq.setImp(Collections.singletonList(setImp(imp, slot, bidRequest.getDevice())));

            szydReq.setBidfloor(imp.getBidfloor());
            szydReq.setRofit(imp.getRofit());
            szydReq.setImpid(imp.getId());
            szydReq.setTagid(imp.getTagid());
            return szydReq;
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return SZYDDeviceReq
     */
    private SZYDDeviceReq setDevice(Device device, User user) {
        if (ObjectUtil.isNotEmpty(device)) {
            return SZYDDeviceReq.builder()
                    .os(SZYDOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .did(device.getDid())
                    .didmd5(device.getDidmd5())
                    .oid(device.getOaid())
                    .oidmd5(device.getOaidmd5())
                    .dpid(device.getDpid())
                    .dpidmd5(device.getDpidmd5())
                    .ifa(device.getIdfa())
                    .ifamd5(device.getIdfamd5())
                    .ip(device.getIp())
                    .ua(device.getUa())
                    .connectiontype(SZYDConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .devicetype(SZYDDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .carrier(SZYDCarrierTypeReqEnum.match(device.getCarrier()))
                    .mac(device.getMac())
                    .macmd5(device.getMacmd5())
                    .h(device.getH())
                    .w(device.getW())
                    .geo(SZYDGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .ssid(device.getSsid())
                    .rom_version(device.getRomv())
                    .update_mark(device.getUpdatemark())
                    .update_time(device.getSystem_update_sec())
                    .boot_mark(device.getBootmark())
                    .boot_time(device.getSystem_init_time())
                    .sys_compiling_time(device.getSyst())
                    .caid(device.getCaid())
                    .caid_version(device.getCaid_version())
                    .installed_app(ObjectUtil.isNotEmpty(user) ? CollectionUtil.isNotEmpty(user.getInstalledAppPkgList()) ? user.getInstalledAppPkgList() : new ArrayList<>() : new ArrayList<>())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app 实体
     *
     * @param app App
     * @return SZYDAppReq
     */
    private SZYDAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return SZYDAppReq.builder()
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .ver(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp 实体
     *
     * @param imp    Imp
     * @param slot   Slot
     * @param device Device
     * @return SZYDImpReq
     */
    private SZYDImpReq setImp(Imp imp, Slot slot, Device device) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(device)) {
            return SZYDImpReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .bidfloor(imp.getBidfloor() + imp.getRofit())
                    .deeplink(1)
                    .ul(OsTypeEnum.IOS.equals(device.getOs()) ? 1 : null)
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(SZYDReq req, SZYDRes res, BidRequest bidRequest, Slot slot) {
        SZYDBidRes ad = res.getSeatbid().getBid().get(0);
        SZYDAdmRes adm = ad.getAdm();
        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(ad.getPrice())
                .build();

        Creative creative = Creative.builder()
                .title(adm.getTitle())
                .textDesc(adm.getDesc())
                .appName(ad.getApp_name())
                .appPkg(ad.getBrand_name())
                .clickUrl(ad.getLanding_url())
                .deeplink(ad.getTarget_url())
                .build();

        if (ad.getAction().equals(3)) {
            creative.setClickUrl(ad.getTarget_url());
            creative.setDeeplink(null);
        }

        if (CollectionUtil.isNotEmpty(adm.getImg())) {
            adm.getImg().forEach(info -> {
                imgs.add(info.getUrl());
                creative.setWidth(info.getW());
                creative.setHeight(info.getH());
            });
        }

        if (ObjectUtil.isNotEmpty(adm.getVideo())){
            SZYDVideoRes videoRes = adm.getVideo();
            creative.setVideoUrl(videoRes.getUrl());
            creative.setVideoWidth(videoRes.getW());
            creative.setVideoHeight(videoRes.getH());
            creative.setDuration(videoRes.getDuration());
        }

        if (ObjectUtil.isNotEmpty(ad.getTracking())){
            SZYDTrackingRes trackingRes = ad.getTracking();
            tracking.add(macroSubstitution(EventTypeEnum.IMP, trackingRes.getImp_trackers(), SZYDMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, trackingRes.getClick_trackers(), SZYDMacroTypeEnum.mappingResult()));

            if (StringUtils.hasText(creative.getAppPkg())){
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, trackingRes.getDownload_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, trackingRes.getDownloaded_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, trackingRes.getInstall_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, trackingRes.getInstalled_trackers(), SZYDMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getDeeplink())){
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, trackingRes.getDplk_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, trackingRes.getDplk_fail_trackers(), SZYDMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getVideoUrl())){
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, trackingRes.getPlayer_start_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, trackingRes.getPlayer_end_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, trackingRes.getPlayer_end_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, trackingRes.getPlayer_end_trackers(), SZYDMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, trackingRes.getPlayer_end_trackers(), SZYDMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
