package com.dezhong.adx.rtb.manager.jugao;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.jugao.enums.*;
import com.dezhong.adx.rtb.manager.jugao.req.JuGaoReq;
import com.dezhong.adx.rtb.manager.jugao.res.bean.JuGaoAdRes;
import com.dezhong.adx.rtb.manager.jugao.res.bean.JuGaoVideoRes;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by cjf on 2021/03/17.
 */
@Component
public class JuGaoParamAdapter extends BasicParamAdapter<JuGaoReq, JuGaoAdRes> {

    public JuGaoParamAdapter() {
        mappingResult = JuGaoMacroTypeEnum.mappingResult();
    }

    @Override
    public JuGaoReq getRequest(BidRequest bidRequest, Slot slot) {
        Device device = bidRequest.getDevice();
        JuGaoReq requestDTO = JuGaoReq.builder()
                .pkgname(bidRequest.getApp().getBundle())
                .appname(urlencoder(bidRequest.getApp().getName()))
                .appv(bidRequest.getApp().getVer())
                .ua(urlencoder(device.getUa()))
                .os(JuGaoOSTypeReqEnum.match(device.getOs()))
                .osv(device.getOsv())
                .carrier(JuGaoCarrierTypeReqEnum.match(device.getCarrier()))
                .conn(JuGaoConnectionTypeReqEnum.match(device.getConnectiontype()))
                .ip(device.getIp())
                .brand(urlencoder(device.getMake()))
                .model(urlencoder(device.getModel()))
                .uuid(StringUtil.isEmpty(device.getDid()) ? device.getIdfa() : device.getDid())
                .anid(device.getDpid())
                .oaid(device.getOaid())
                .mac(device.getMac())
                .openudid(device.getOpenudid())
                //.uuidmd5(StringUtil.isEmpty(device.getDidmd5()) ? device.getIdfamd5() : device.getDidmd5())
                .macmd5(device.getMacmd5())
                .anidmd5(device.getDpidmd5())
                .imsi(device.getImsi())
                .pw(device.getW())
                .ph(device.getH())
                .orientation(device.getOrientation().getId())
                .ssid(device.getSsid())
                .romversion(device.getRomv())
                .syscompilingtime(device.getSyst())
                .sys_memory_size(ObjectUtils.isNotEmpty(device.getMem_total()) ? (int) (device.getMem_total() / 1024 / 1024 / 1024) : 0)
                .sys_disk_size(ObjectUtils.isNotEmpty(device.getDisk_total()) ? (int) (device.getDisk_total() / 1024 / 1024 / 1024) : 0)
                .sys_cpu_num(device.getCpu_num())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .caid(device.getCaid())
                .hms_ver(device.getHmscore())
                .appstore_version(device.getAppstore_ver())
                .hardwareMachine(device.getHardware_machine())
                .elapseTime(device.getDevice_start_sec())
                .build();

        for (Imp imp : bidRequest.getImp()) {
            requestDTO.setImpid(imp.getId());
            requestDTO.setTagid(imp.getTagid());
            requestDTO.setBidfloor(imp.getBidfloor());
            requestDTO.setRofit(imp.getRofit());

            requestDTO.setAdid(slot.getDspSlotCode());
            requestDTO.setWidth(imp.getH());
            requestDTO.setHeight(imp.getW());
            requestDTO.setIsdeeplink(imp.getDplink());
            requestDTO.setAdtype(JuGaoAdTypeReqEnum.match(slot.getSlotTypeId()));
            if (imp.getBidfloor() > 0){
                requestDTO.setMin_cpm_price(imp.getBidfloor() + imp.getRofit());
            }
            return requestDTO;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(JuGaoReq juGaoReq, JuGaoAdRes ad, BidRequest bidRequest, Slot slot) {

//        JuGaoAdRes ad = ads.get(0);
        List<Track> tracking = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(juGaoReq.getImpid())
                .tagid(juGaoReq.getTagid())
                .rofit(juGaoReq.getRofit())
                .bidPrice(juGaoReq.getBidfloor())
                .basePrice(ad.getPrice())
                .slot(slot)
                .build();
        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getClickurl())
                .title(ad.getDisplaytitle())
                .textDesc(ad.getDisplaytext())
                .build();
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImgtracking()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getThclkurl()));
        if (StringUtils.hasText(ad.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_START, ad.getDeeplink_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplink_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplinkfail_urls()));
        }

        // 判断是否是下载类
        if (ad.getAdct() == 2) {
            creative.setAppPkg(ad.getApp_package());
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownload_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownloaded_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstall_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstalled_urls()));
        }

        // 设置视频回调
        if (ObjectUtils.isNotEmpty(ad.getVideo())) {
            JuGaoVideoRes video = ad.getVideo();
            Map<JuGaoTrackerTyepResEnum, List<String>> trackMap = new HashMap<>();
            video.getPlaytracksinfo().forEach(item -> trackMap.put(item.getTracktype(), item.getUrls()));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_START, JuGaoTrackerTyepResEnum.VSTART, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_END, JuGaoTrackerTyepResEnum.VCOMPLETE, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_CLOSE, JuGaoTrackerTyepResEnum.VCLOSE, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_SKIP, JuGaoTrackerTyepResEnum.VSKIP, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_MUTE, JuGaoTrackerTyepResEnum.VMUTE, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_ONE_QUARTER, JuGaoTrackerTyepResEnum.VPFQ, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_HALF, JuGaoTrackerTyepResEnum.VPM, trackMap));
            tracking.add(matchReportUrl(EventTypeEnum.VIDEO_THREE_QUARTER, JuGaoTrackerTyepResEnum.VPTQ, trackMap));
            creative.setVideoUrl(ad.getVideo().getUrl());
            creative.setVideoHeight(ad.getVideo().getHeight());
            creative.setVideoWidth(ad.getVideo().getWidth());
            creative.setVideoSize(ad.getVideo().getLength());
            creative.setDuration(ad.getVideo().getDuration());
        }

        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        if (StringUtil.isNotEmpty(ad.getImgurl())) {
            imgs.add(ad.getImgurl());
        }
        if (StringUtil.isNotEmpty(ad.getIcon())) {
            imgs.add(ad.getIcon());
        }
        if (CollectionUtil.isNotEmpty(ad.getImgs())) {
            imgs.addAll(ad.getImgs());
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

//    public BidResponse getResponse(List<JuGaoAdRes> ads, JuGaoReq juGaoReq, BidRequest bidRequest, Slot slot) {
//
//    }
}
