package com.dezhong.adx.rtb.manager.zyyd;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.zixuan.enums.ZiXuanOsTypeEnum;
import com.dezhong.adx.rtb.manager.zyyd.enums.ZyydCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.zyyd.enums.ZyydConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.zyyd.enums.ZyydMacroTypeEnum;
import com.dezhong.adx.rtb.manager.zyyd.req.ZyydReq;
import com.dezhong.adx.rtb.manager.zyyd.req.bean.ZyydAppReq;
import com.dezhong.adx.rtb.manager.zyyd.req.bean.ZyydDeviceReq;
import com.dezhong.adx.rtb.manager.zyyd.req.bean.ZyydGpsReq;
import com.dezhong.adx.rtb.manager.zyyd.req.bean.ZyydNetworkReq;
import com.dezhong.adx.rtb.manager.zyyd.res.bean.*;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by cjf on 2021/05/26.
 */
@Component
public class ZyydParamAdapter extends BasicParamAdapter<ZyydReq, ZyydAdsRes> {

    public ZyydParamAdapter(){mappingResult = ZyydMacroTypeEnum.mappingResult();}

    @Override
    public ZyydReq getRequest(BidRequest bidRequest, Slot slot) {
        Device device = bidRequest.getDevice();

        ZyydAppReq appReq = ZyydAppReq.builder()
                .version(bidRequest.getApp().getVer())
                .name(bidRequest.getApp().getName())
                .package_name(bidRequest.getApp().getBundle())
                .build();
        ZyydNetworkReq networkReq = ZyydNetworkReq.builder()
                .operator(ZyydCarrierTypeReqEnum.match(device.getCarrier()))
                .type(ZyydConnectionTypeReqEnum.match(device.getConnectiontype()))
                .build();
        ZyydDeviceReq deviceReq = ZyydDeviceReq.builder()
                .os(ZiXuanOsTypeEnum.match(device.getOs()).toString())
                .os_version(device.getOsv())
                .ua(device.getUa())
                .width(device.getW())
                .height(device.getH())
                .imei(device.getDid())
                .imeimd5(device.getDidmd5())
                .update_mark(device.getUpdatemark())
                .boot_mark(device.getBootmark())
                .oaid(device.getOaid())
                .idfa(device.getIdfa())
                .openudid(device.getOpenudid())
                .mac(device.getMac())
                .macmd5(device.getMacmd5())
                .ssid(device.getSsid())
                .rom_version(device.getRomv())
                .sys_compiling_time(device.getSyst())
                .aid(device.getDpid())
                .vendor(device.getMake())
                .model(device.getModel())
                .ppi(device.getPpi())
                .startup_time(device.getDevice_start_sec())
                .mb_time(device.getSystem_update_sec())
                .country_code(device.getCountry())
                .mem_total(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().intValue() : null)
                .disk_total(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().intValue() : null)
                .local_tz_name(device.getTime_zone())
                .cpu_num(ObjectUtil.isNotEmpty(device.getCpu_num()) ? device.getCpu_num().toString() : null)
                .build();
        ZyydGpsReq gpsReq = ZyydGpsReq.builder()
                .lat(device.getGeo().getLat())
                .lng(device.getGeo().getLat())
                .build();
        for (Imp imp : bidRequest.getImp()) {
            ZyydReq requestDTO = ZyydReq.builder()
                    .version("3.1")
                    .slotid(slot.getDspSlotCode())
                    .ip(device.getIp())
//                    .tagidx(slot.getDspSlotExt())
                    .app(JSON.toJSONString(appReq))
                    .device(JSON.toJSONString(deviceReq))
                    .network(JSON.toJSONString(networkReq))
                    .gps(JSON.toJSONString(gpsReq))
                    .build();
            if (imp.getBidfloor() > 0 && imp.getRofit() > 0){
                requestDTO.setBidfloorx(imp.getBidfloor().doubleValue() + imp.getRofit().doubleValue());
            }
            requestDTO.setImpid(imp.getId());
            requestDTO.setBidfloor(imp.getBidfloor());
            requestDTO.setRofit(imp.getRofit());
            requestDTO.setTagid(imp.getTagid());
            return requestDTO;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(ZyydReq zyydReq, ZyydAdsRes ads, BidRequest bidRequest, Slot slot) {

// 封装图片类型
        List<String> imgs = new ArrayList<>();
        List<Track> tracking = new ArrayList<>();
        ZyydNativeRes ad = ads.getNativex();
        ZyydAssetsDataRes dataRes = new ZyydAssetsDataRes();
        ZyydAssetsImgRes imgRes = null;
        ZyydAssetsTitleRes titleRes = new ZyydAssetsTitleRes();
        ZyydAssetsVideRes videRes = null;
        if (CollectionUtil.isNotEmpty(ad.getAssets())) {
            for (ZyydAssetsRes asset : ad.getAssets()) {
                if (ObjectUtil.isNotEmpty(asset.getTitle())) {
                    titleRes = asset.getTitle();
                }
                if (ObjectUtil.isNotEmpty(asset.getImg())) {
                    imgRes = asset.getImg();
                }
                if (ObjectUtil.isNotEmpty(asset.getVideo())) {
                    videRes = asset.getVideo();
                }
                if (ObjectUtil.isNotEmpty(asset.getData())) {
                    dataRes = asset.getData();
                }
            }
        }

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(zyydReq.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .rofit(zyydReq.getRofit())
                .bidPrice(zyydReq.getBidfloor())
                .basePrice(ads.getPrice())
                .build();
        if (bidResponse.getBasePrice() > (zyydReq.getBidfloor() + zyydReq.getRofit())) {
            bidResponse.setRofit(bidResponse.getBasePrice() - zyydReq.getBidfloor() - 1);
        }
        Creative creative = Creative.builder()
//                .deeplink(ad.getLink().getFallback())
//                .clickUrl(ad.getLink().getUrl())
                .title(titleRes.getText())
                .textDesc(dataRes.getValue())
                .mini_program_id(ad.getWx_mini_user())
                .mini_program_path(ad.getWx_mini_path())
                .build();
        if (!StringUtils.hasText(ad.getLink().getFallback())){
            creative.setClickUrl(ad.getLink().getUrl());
        }else if (StringUtils.hasText(ad.getLink().getFallback())){
            creative.setDeeplink(ad.getLink().getUrl());
            creative.setClickUrl(ad.getLink().getFallback());
        }
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImptrackers(), ZyydMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getLink().getClicktrackers(), ZyydMacroTypeEnum.mappingResult()));
        if (StringUtils.hasText(ad.getLink().getFallback())) {
            Map<Integer, List<String>> deepLinkMap = new HashMap<>();
            ad.getDeeplinktrackers().forEach(item -> deepLinkMap.put(item.getEvent(), item.getImp()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, deepLinkMap.getOrDefault(103, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, deepLinkMap.getOrDefault(104, null), ZyydMacroTypeEnum.mappingResult()));
        }

        //// 判断是否是下载类
        //if (ad.getInteraction_type() == 2) {
        //    creative.setAppPkg(ad.getApp_package());
        //    tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownload_begin_urls()));
        //    tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownload_end_urls()));
        //    tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstall_begin_urls()));
        //    tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstall_end_urls()));
        //}

        // 设置视频回调
        if (ObjectUtils.isNotEmpty(videRes)) {
            Map<Integer, List<String>> videoReportMap = new HashMap<>();
            videRes.getEvent_imp().forEach(item -> videoReportMap.put(item.getEvent(), item.getImp()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoReportMap.getOrDefault(0, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoReportMap.getOrDefault(4, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, videoReportMap.getOrDefault(6, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, videoReportMap.getOrDefault(5, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, videoReportMap.getOrDefault(1, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, videoReportMap.getOrDefault(2, null), ZyydMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, videoReportMap.getOrDefault(3, null), ZyydMacroTypeEnum.mappingResult()));
            creative.setVideoUrl(videRes.getVideo_url());
            creative.setDuration(videRes.getDuration());
            imgs.add(videRes.getCover_url());
            creative.setWidth(videRes.getCover_width());
            creative.setHeight(videRes.getCover_height());
        }

        if (ObjectUtil.isNotEmpty(imgRes)) {
            imgs.add(imgRes.getUrl());
            creative.setWidth(imgRes.getW());
            creative.setHeight(imgRes.getH());

        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }


//    public BidResponse getResponse(ZyydAdsRes ads, ZyydReq zyydReq, BidRequest bidRequest, Slot slot) {
//    }
}
