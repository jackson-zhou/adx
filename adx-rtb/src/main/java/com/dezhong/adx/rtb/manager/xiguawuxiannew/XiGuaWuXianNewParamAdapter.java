package com.dezhong.adx.rtb.manager.xiguawuxiannew;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.neums.XiGuaWuXianCarrierTypeEnum;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.neums.XiGuaWuXianMacroTypeEnum;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.neums.XiGuaWuXinNetWorkTypeEnum;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.req.XiGuaWuXianReq;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.XiGuaWuXianRes;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean.XiGuaWuXianAppEventRes;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean.XiGuaWuXianDataRes;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean.XiGuaWuXianVideoEventRes;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean.XiGuaWuXianVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

;

/**
 * @author zby  2023/2/1 11:36
 */
@Component
public class XiGuaWuXianNewParamAdapter extends BasicParamAdapter<XiGuaWuXianReq, XiGuaWuXianRes> {

    @Override
    public XiGuaWuXianReq getRequest(BidRequest bidRequest, Slot slot) {
        if (ObjectUtil.isEmpty(bidRequest) || ObjectUtil.isEmpty(bidRequest.getDevice()) || ObjectUtil.isEmpty(bidRequest.getApp()) || ObjectUtil.isEmpty(slot) || CollectionUtil.isEmpty(bidRequest.getImp())) {
            return null;
        }
        Device device = bidRequest.getDevice();
        App app = bidRequest.getApp();
        Geo geo = bidRequest.getDevice().getGeo();
        for (Imp imp : bidRequest.getImp()) {
            XiGuaWuXianReq xiGuaWuXianReq = XiGuaWuXianReq.builder()
                    .appid(slot.getDspSlotExt())
                    .tagid(Integer.parseInt(slot.getDspSlotCode()))
                    .idfa(device.getIdfa())
                    .idfa_md5(device.getIdfamd5())
                    .idfv(device.getIdfv())
                    .openudid(device.getOpenudid())
                    .caid(device.getCaid())
                    .androidid(device.getDpid())
                    .androidid_md5(device.getDpidmd5())
                    .imei(device.getDid())
                    .imei_md5(device.getDidmd5())
                    .oaid(device.getOaid())
                    .bundle(app.getBundle())
                    .appv(app.getVer())
                    .ip(device.getIp())
                    .ua(device.getUa())
                    .hms_ver(device.getHmscore())
                    .hwag_ver(device.getAppstore_ver())
                    .os(OsTypeEnum.IOS.equals(device.getOs()) ? "ios" : "android")
                    .osv(device.getOsv())
                    .syscpmtime(StringUtils.hasText(device.getSyst()) ? Long.parseLong(device.getSyst()) : 0)
                    .startuptime(StringUtils.hasText(device.getDevice_start_sec()) ? Long.parseLong(device.getDevice_start_sec()) : 0)
                    .mbtime(StringUtils.hasText(device.getSystem_update_sec()) ? Long.parseLong(device.getSystem_update_sec()) : 0)
                    .cpunum(device.getCpu_num())
                    .disktotal(device.getDisk_total())
                    .memtotal(device.getMem_total())
                    .mac(device.getMac())
                    .imsi(device.getImsi())
                    .brand(device.getMake())
                    .hwv(device.getOs().equals(OsTypeEnum.ANDROID) ? device.getOsl().toString() : "unkown")
                    .serialno(device.getSerialno())
                    .rom_version(device.getRomv())
                    .mccmnc(device.getCarrier().getIndex().toString())
                    .make(device.getMake())
                    .model(device.getModel())
                    .connectiontype(XiGuaWuXinNetWorkTypeEnum.match(device.getConnectiontype()))
                    .carrier(XiGuaWuXianCarrierTypeEnum.getCarrierType(device.getCarrier()).getV())
                    .wssid(device.getSsid())
                    .uid(device.getUserId())
                    .width(device.getW().toString())
                    .height(device.getH().toString())
                    .screentype(device.getOrientation().getId().toString())
                    .ppi(device.getPpi())
                    .dip(device.getDip() != null ? device.getDip().toString() : "")
                    .dplink(1)
                    .bootmark(device.getBootmark())
                    .upgrademark(device.getUpdatemark())
                    .appstore_version(device.getAppstore_ver())
                    .bidid(imp.getId())
                    .build();

            if (geo != null){
                xiGuaWuXianReq.setLat(geo.getLat() != null ? geo.getLat().toString() : "");
                xiGuaWuXianReq.setLon(geo.getLon() != null ? geo.getLon().toString() : "");
                xiGuaWuXianReq.setLlt(geo.getLlt() != null ? geo.getLlt() : "");
            }

            xiGuaWuXianReq.setBidfloor(imp.getBidfloor());
            xiGuaWuXianReq.setRofit(imp.getRofit());
            xiGuaWuXianReq.setImpid(imp.getId());
            return xiGuaWuXianReq;
        }
        return null;
    }


    @Override
    public BidResponse getResponse(XiGuaWuXianReq req, XiGuaWuXianRes res, BidRequest bidRequest, Slot slot) {

        // 广告信息
        XiGuaWuXianDataRes ad = res.getData();

        // 封装上报链接
        List<Track> tracking = new ArrayList<>();

        //封装图片集合
        List<String> images = new ArrayList<>();

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(0)
                .build();

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDes())
                .width(StringUtils.hasText(ad.getWidth()) ? Integer.parseInt(ad.getWidth()) : 0)
                .height(StringUtils.hasText(ad.getHeight()) ? Integer.parseInt(ad.getHeight()) : 0)
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getLink())
                .appName(ad.getAppname())
                .appPkg(ad.getBundle())
                .imgUrl(images)
                .build();


        // 封装视频相关的素材和上报。
        if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            XiGuaWuXianVideoRes video = ad.getVideo();
            images.add(video.getCover());
            images.add(video.getEndcard());
            creative.setVideoUrl(video.getUrl());
            creative.setVideoWidth(video.getWidth());
            creative.setVideoHeight(video.getHeight());
            creative.setVideoType(video.getMimetype());
            creative.setDuration(video.getDuration());
            if (ObjectUtil.isNotEmpty(ad.getVideo_event())) {
                XiGuaWuXianVideoEventRes videoEventRes = ad.getVideo_event();
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoEventRes.getStart_play(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, videoEventRes.getPay_25(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, videoEventRes.getPay_50(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, videoEventRes.getPay_75(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoEventRes.getPay_100(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, videoEventRes.getSkiptrack(), XiGuaWuXianMacroTypeEnum.mappingResult()));
            }
        }

        if (CollectionUtil.isNotEmpty(ad.getPiclist())) {
            images.addAll(ad.getPiclist());
        }

        // 封装链接
        if (ObjectUtil.isNotEmpty(ad.getApp_event())) {
            XiGuaWuXianAppEventRes eventRes = ad.getApp_event();
            tracking.add(macroSubstitution(EventTypeEnum.IMP, eventRes.getShow(), XiGuaWuXianMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, eventRes.getClick(), XiGuaWuXianMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLOSE, eventRes.getClose(), XiGuaWuXianMacroTypeEnum.mappingResult()));
            //判断是否下载类
            if (CollectionUtil.isNotEmpty(eventRes.getStart_down())) {
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, eventRes.getStart_down(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, eventRes.getDown_done(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, eventRes.getStart_install(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, eventRes.getInstall_done(), XiGuaWuXianMacroTypeEnum.mappingResult()));
            }
            if (StringUtils.hasText(creative.getDeeplink())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, eventRes.getDeeplink_open_ok(), XiGuaWuXianMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, eventRes.getDeeplink_open_fail(), XiGuaWuXianMacroTypeEnum.mappingResult()));
            }
        }

        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
