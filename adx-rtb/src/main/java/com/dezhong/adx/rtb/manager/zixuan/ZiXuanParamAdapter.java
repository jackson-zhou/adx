package com.dezhong.adx.rtb.manager.zixuan;

import com.alibaba.csp.sentinel.util.StringUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.zixuan.enums.*;
import com.dezhong.adx.rtb.manager.zixuan.req.ZiXuanReq;
import com.dezhong.adx.rtb.manager.zixuan.res.bean.ZiXuanAdRes;
import com.dezhong.adx.rtb.manager.zixuan.res.bean.ZiXuanVideoRes;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by cjf on 2021/05/26.
 */
@Component
public class ZiXuanParamAdapter extends BasicParamAdapter<ZiXuanReq, ZiXuanAdRes> {

    public ZiXuanParamAdapter() {
        mappingResult = ZiXuanMacroTypeReqEnum.mappingResult();
    }

    @Override
    public ZiXuanReq getRequest(BidRequest bidRequest, Slot slot) {
        Device device = bidRequest.getDevice();
        ZiXuanReq requestDTO = ZiXuanReq.builder()
                .app_name(bidRequest.getApp().getName())
                .app_package(bidRequest.getApp().getBundle())
                .app_ver(bidRequest.getApp().getVer())
                .ip(device.getIp())
                .user_agent(device.getUa())
                .os_type(ZiXuanOsTypeEnum.match(device.getOs()))
                .os_version(device.getOsv())
                .imei(device.getDid())
                .oaid(device.getOaid())
                .android_id(device.getDpid())
                .imsi(device.getImsi())
                .idfa(device.getIdfa())
                .idfv(device.getIdfv())
                .openudid(device.getOpenudid())
                .caid(device.getCaid())
                .mac(device.getMac())
                .imei_md5(device.getDidmd5())
                .android_id_md5(device.getDpidmd5())
                .mac(device.getMacmd5())
                .vendor(device.getMake())
                .model(device.getModel())
                .serialno(device.getSerialno())
                .screen_orientation(ZiXuanOrientationTypeReqEnum.match(device.getOrientation()))
                .screen_width(device.getW())
                .screen_height(device.getH())
                .screen_dpi(device.getPpi())
                .screen_density(device.getDip())
                .connection_type(ZiXuanConnectionTypeReqEnum.match(device.getConnectiontype()))
                .device_type(1)
                .carrier(ZiXuanCarrierTypeReqEnum.match(device.getCarrier()))
                .mccmnc(device.getCarrier().getIndex())
                .ssid(device.getSsid())
                .rom_version(device.getRomv())
                .latitude(device.getGeo().getLat())
                .longitude(device.getGeo().getLon())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .build();

        for (Imp imp : bidRequest.getImp()) {
            requestDTO.setId(imp.getId());
            requestDTO.setSlot_id(Integer.valueOf(slot.getDspSlotCode()));
            requestDTO.setSlot_width(imp.getW());
            requestDTO.setSlot_height(imp.getH());
            requestDTO.setImpid(imp.getId());
            requestDTO.setTagid(imp.getTagid());
            requestDTO.setBidfloor(imp.getBidfloor());
            requestDTO.setRofit(imp.getRofit());
            return requestDTO;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(ZiXuanReq ziXuanReq, ZiXuanAdRes ad, BidRequest bidRequest, Slot slot) {

        List<Track> tracking = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(ziXuanReq.getImpid())
                .tagid(ziXuanReq.getTagid())
                .slot(slot)
                .rofit(ziXuanReq.getRofit())
                .bidPrice(ziXuanReq.getBidfloor())
                .build();
        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink_url())
                .clickUrl(ad.getClick_url())
                .title(ad.getTitle())
                .textDesc(ad.getDescription())
                .build();
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImpression_urls()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClick_urls()));
        if (StringUtils.hasText(ad.getDeeplink_url())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplink_success_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplink_fail_urls()));
        }

        // 判断是否是下载类
        if (ad.getInteraction_type() == 2) {
            creative.setAppPkg(ad.getApp_package());
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownload_begin_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownload_end_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstall_begin_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstall_end_urls()));
        }

        // 设置视频回调
        if (ObjectUtils.isNotEmpty(ad.getVideo())) {
            ZiXuanVideoRes videoRes = ad.getVideo();
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoRes.getVideo_begin_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoRes.getVideo_end_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, videoRes.getVideo_close_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, videoRes.getVideo_skip_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, videoRes.getVideo_mute_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, videoRes.getVideo_first_quartile_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, videoRes.getVideo_midpoint_urls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, videoRes.getVideo_third_quartile_urls()));
            creative.setVideoUrl(videoRes.getUrl());
            creative.setDuration(videoRes.getDuration());
            creative.setVideoWidth(videoRes.getWidth());
            creative.setVideoHeight(videoRes.getHeight());
        }

        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(ad.getImages())) {
            imgs.addAll(ad.getImages());
            creative.setWidth(ad.getWidth());
            creative.setHeight(ad.getHeight());

        }
        if (StringUtil.isNotEmpty(ad.getIcon_url())) {
            imgs.add(ad.getIcon_url());
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

//    public BidResponse getResponse(List<ZiXuanAdRes> ads, ZiXuanReq ziXuanReq, BidRequest bidRequest, Slot slot) {
//
//    }
}
