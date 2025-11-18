package com.dezhong.adx.rtb.manager.kuaishou;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.kuaishou.enums.*;
import com.dezhong.adx.rtb.manager.kuaishou.req.KuaiShouReq;
import com.dezhong.adx.rtb.manager.kuaishou.req.bean.*;
import com.dezhong.adx.rtb.manager.kuaishou.res.bean.KuaiShouAdBaseInfoBeanRes;
import com.dezhong.adx.rtb.manager.kuaishou.res.bean.KuaiShouAdConversionInfoBeanRes;
import com.dezhong.adx.rtb.manager.kuaishou.res.bean.KuaiShouAdInfoBeanRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author Szl
 * @date 2022/5/23 11:26
 */
@Slf4j
@Component
public class KuaiShouParamAdapter extends BasicParamAdapter<KuaiShouReq, KuaiShouAdInfoBeanRes> {

    public KuaiShouParamAdapter() {
        mappingResult = KuaiShouMacroTypeEnum.mappingResult();
    }

    @Override
    public KuaiShouReq getRequest(BidRequest bidRequest, Slot slot) {
        KuaiShouConfig config = JSON.parseObject(slot.getDspSlotExt(), KuaiShouConfig.class);
        for (Imp imp : bidRequest.getImp()) {
            int bidDspPrice = 0;
            if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
                // 没带价格不请求
                if (imp.getBidfloor() == 0) {
                    continue;
                }
                bidDspPrice = imp.getBidfloor() + imp.getRofit();
            }
            KuaiShouReq kuaiShouReq = KuaiShouReq.builder()
                    .protocolVersion("1.1.15")
                    .appInfo(setApp(bidRequest.getApp(), config))
                    .impInfo(setImp(imp, slot, bidDspPrice))
                    .deviceInfo(setDevice(bidRequest.getDevice()))
                    .networkInfo(setNetworkInfo(bidRequest.getDevice()))
                    .geoInfo(setGeo(ObjectUtil.isNotEmpty(bidRequest.getDevice()) ? bidRequest.getDevice().getGeo() : null))
                    .build();

            kuaiShouReq.setBidfloor(imp.getBidfloor());
            kuaiShouReq.setRofit(imp.getRofit());
            kuaiShouReq.setImpid(imp.getId());
            kuaiShouReq.setTagid(imp.getTagid());
            return kuaiShouReq;
        }
        return null;
    }

    /**
     * 手动设置 geo实体
     *
     * @param geo Geo
     * @return KuaiShouGeoInfoBeanReq
     */
    private KuaiShouGeoInfoBeanReq setGeo(Geo geo) {
        if (ObjectUtil.isNotEmpty(geo)) {
            return KuaiShouGeoInfoBeanReq.builder()
                    .latitude(geo.getLat())
                    .longitude(geo.getLon())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 NetworkInfo 实体
     *
     * @param device Device
     * @return KuaiShouNetworkInfoBeanReq
     */
    private KuaiShouNetworkInfoBeanReq setNetworkInfo(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return KuaiShouNetworkInfoBeanReq.builder()
                    .ip(device.getIp())
                    .mac(device.getMac())
                    .macMd5(device.getMacmd5())
                    .connectionType(KuaiShouConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .operatorType(KuaiShouCarrierTypeReqEnum.match(device.getCarrier()))
                    .build();
        }
        return null;
    }

    /**
     * 手动 设置 imp 实体
     *
     * @param imp         Imp
     * @param slot        Slot
     * @param bidDspPrice
     * @return List<KuaiShouImpInfoBeanReq>
     */
    private List<KuaiShouImpInfoBeanReq> setImp(Imp imp, Slot slot, Integer bidDspPrice) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            return Collections.singletonList(KuaiShouImpInfoBeanReq.builder()
                    .posId(Long.parseLong(slot.getDspSlotCode()))
                    .adNum(1)
                    .adStyle(KuaiShouAdTypeReqEnum.match(slot.getDspSlotTypeId()))
                    .cpmBidFloor(bidDspPrice)
                    .width(imp.getW())
                    .height(imp.getH())
                    .build());
        }
        return null;
    }

    /**
     * 手动设置 Device实体
     *
     * @param device Device
     * @return KuaiShouDeviceInfoBeanReq
     */
    private KuaiShouDeviceInfoBeanReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return KuaiShouDeviceInfoBeanReq.builder()
                    .idfa(device.getIdfa())
                    .imei(device.getDid())
                    .imeiMd5(device.getDidmd5())
                    .oaid(device.getOaid())
                    .osType(KuaiShouOsTypeEnum.match(device.getOs()))
                    .osVersion(device.getOsv())
                    .language("zh")
                    .screenWidth(device.getH())
                    .screenHeight(device.getW())
                    .androidId(device.getDpid())
                    .androidIdMd5(device.getDpidmd5())
                    .deviceModel(device.getModel())
                    .deviceBrand(device.getMake())
                    .deviceVendor("unknown")
                    .platform(KuaiShouDeviceTypeEnum.match(device.getOs()))
                    .deviceNameMd5(DigestUtils.md5DigestAsHex(device.getMake().getBytes(StandardCharsets.UTF_8)))
                    .physicalMemoryKBytes(device.getMem_total())
                    .hardDiskSizeKBytes(device.getDisk_total())
                    .country("CHN")
                    .timeZone(device.getTime_zone())
                    .systemUpdateTimeNanoSec(device.getSystem_update_sec())
                    .systemBootTimeMilliSec(device.getDevice_start_sec())
                    .deviceFileTime(device.getSystem_init_time())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app    App
     * @param config KuaiShouConfig
     * @return KuaiShouAppInfoBeanReq
     */
    private KuaiShouAppInfoBeanReq setApp(App app, KuaiShouConfig config) {
        if (ObjectUtil.isNotEmpty(app)) {
            return KuaiShouAppInfoBeanReq.builder()
                    .appId(config.getAppid())
                    .name(app.getName())
                    .packageName(app.getBundle())
                    .version(app.getVer())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(KuaiShouReq req, KuaiShouAdInfoBeanRes res, BidRequest bidRequest, Slot slot) {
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
                .build();
        if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
            bidResponse.setBasePrice(ObjectUtil.isNotEmpty(res.getAdBaseInfo().getEcpm()) ? res.getAdBaseInfo().getEcpm() : 0);
            // 如果是竞价模式，价格返回0不填充素材给媒体
            if (bidResponse.getBasePrice() <= 0) {
                return null;
            }
        }
        KuaiShouAdBaseInfoBeanRes adBaseInfo = res.getAdBaseInfo();
        Creative creative = Creative.builder()
                .title(adBaseInfo.getAdActionDescription())
                .logoSource(adBaseInfo.getAdSourceDescription())
                .textDesc(adBaseInfo.getAdDescription())
                .appName(adBaseInfo.getAppName())
                .appPkg(adBaseInfo.getAppPackageName())
                .appVersionCode(adBaseInfo.getAppVersion())
                .appIconUrl(adBaseInfo.getAppIconUrl())
                .appPublisher(adBaseInfo.getCorporationName())
                .build();

        List<String> impList = new ArrayList<>();
        List<String> clickList = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(res.getAdTrackInfo())) {
            res.getAdTrackInfo().forEach(t -> {
                if (t.getType().equals(1)) {
                    impList.addAll(t.getUrl());
                } else if (t.getType().equals(2)) {
                    clickList.addAll(t.getUrl());
                }
            });
        }

        if (StringUtils.hasText(adBaseInfo.getShowUrl())) {
            impList.add(adBaseInfo.getShowUrl());
        }
        if (StringUtils.hasText(adBaseInfo.getClickUrl())) {
            clickList.add(adBaseInfo.getClickUrl());
        }

        if (ObjectUtil.isNotEmpty(res.getAdConversionInfo())) {
            KuaiShouAdConversionInfoBeanRes adc = res.getAdConversionInfo();
            if (StringUtils.hasText(adc.getH5Url())) {
                creative.setClickUrl(adc.getH5Url());
            } else if (StringUtils.hasText(adc.getAppDownloadUrl())) {
                creative.setClickUrl(adc.getAppDownloadUrl());
            }
            creative.setDeeplink(adc.getDeeplinkUrl());
            if (StringUtils.hasText(adc.getDeeplinkUrl())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, null, KuaiShouMacroTypeEnum.mappingResult()));
            }
        }

        bidResponse.setNurl(adBaseInfo.getConvUrl().replace("__ACTION__", "600"));
        tracking.add(macroSubstitution(EventTypeEnum.IMP, impList, KuaiShouMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, clickList, KuaiShouMacroTypeEnum.mappingResult()));
        if (adBaseInfo.getAdOperationType() == 1) {
            creative.setAppName(adBaseInfo.getAppName());
            creative.setAppPkg(adBaseInfo.getAppPackageName());
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, Collections.singletonList(adBaseInfo.getConvUrl().replace("__ACTION__", "30")), KuaiShouMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, Collections.singletonList(adBaseInfo.getConvUrl().replace("__ACTION__", "31")), KuaiShouMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, Collections.singletonList(adBaseInfo.getConvUrl().replace("__ACTION__", "32")), KuaiShouMacroTypeEnum.mappingResult()));
        }

        if (ObjectUtil.isNotEmpty(res.getAdMaterialInfo())) {
            res.getAdMaterialInfo().getMaterialFeature().forEach(sc -> {
                if (sc.getFeatureType().equals(1)) {
                    creative.setVideoUrl(sc.getMaterialUrl());
                    imgs.add(sc.getCoverUrl());
                    creative.setDuration(sc.getVideoDuration());
                    creative.setVideoHeight(sc.getVideoHeight());
                    creative.setVideoWidth(sc.getVideoWidth());
                } else {
                    imgs.add(sc.getMaterialUrl());
                    creative.setWidth(sc.getMaterialSize().getWidth());
                    creative.setHeight(sc.getMaterialSize().getHeight());
                }
            });
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

}
