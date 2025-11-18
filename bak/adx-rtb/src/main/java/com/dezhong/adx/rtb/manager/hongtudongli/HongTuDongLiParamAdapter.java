package com.dezhong.adx.rtb.manager.hongtudongli;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.hongtudongli.enums.HongTuDongLiCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.hongtudongli.enums.HongTuDongLiConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.hongtudongli.enums.HongTuDongLiMacroTypeEnum;
import com.dezhong.adx.rtb.manager.hongtudongli.enums.HongTuDongLiOsTypeEnum;
import com.dezhong.adx.rtb.manager.hongtudongli.req.HongTuDongLiReq;
import com.dezhong.adx.rtb.manager.hongtudongli.req.bean.*;
import com.dezhong.adx.rtb.manager.hongtudongli.res.HongTuDongLiRes;
import com.dezhong.adx.rtb.manager.hongtudongli.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2022/11/22 16:16.
 */
@Component
public class HongTuDongLiParamAdapter extends BasicParamAdapter<HongTuDongLiReq, HongTuDongLiRes> {
    public HongTuDongLiParamAdapter(){mappingResult = HongTuDongLiMacroTypeEnum.mappingResult();
    }

    @Override
    public HongTuDongLiReq getRequest(BidRequest bidRequest, Slot slot) {
        HongTuDongLiReq hongTuDongLiReq = HongTuDongLiReq.builder()
                .id(getBidId())
                .version("1.0")
                .app(setApp(bidRequest.getApp(), bidRequest.getDevice()))
                .device(setDevice(bidRequest.getDevice()))
                .build();

        HongTuDongLiConfig config = JSON.parseObject(slot.getDspSlotExt(), HongTuDongLiConfig.class);

        for (Imp imp : bidRequest.getImp()) {
            hongTuDongLiReq.setImp(Collections.singletonList(setImp(imp, slot, config)));

            hongTuDongLiReq.setBidfloor(imp.getBidfloor());
            hongTuDongLiReq.setRofit(imp.getRofit());
            hongTuDongLiReq.setImpid(imp.getId());
            hongTuDongLiReq.setTagid(imp.getTagid());
            return hongTuDongLiReq;
        }
        return null;
    }

    private HongTuDongLiDeviceReq setDevice(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return HongTuDongLiDeviceReq.builder()
                    .os(HongTuDongLiOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .did(device.getDid())
                    .didmd5(device.getDidmd5())
                    .oid(device.getOaid())
                    .ifa(device.getIdfa())
                    .ifamd5(device.getIdfamd5())
                    .oidmd5(device.getOaidmd5())
                    .caid(device.getCaid())
                    .androidid(device.getDpid())
                    .androididmd5(device.getDpidmd5())
                    .mac(device.getMac())
                    .ip(device.getIp())
                    .ua(device.getUa())
                    .connectiontype(HongTuDongLiConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .brand(device.getMake())
                    .carrier(HongTuDongLiCarrierTypeReqEnum.match(device.getCarrier()))
                    .screenheight(device.getH())
                    .screenwidth(device.getW())
                    .ppi(device.getPpi())
                    .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().intValue() : null)
                    .geo(HongTuiDongLiGeoReq.builder()
                            .lon(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat() : 0.00D : 0.00D)
                            .lat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon() : 0.00D : 0.00D)
                            .build())
                    .hms(device.getHmscore())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .build();
        }
        return null;
    }

    /**
     * 手动 设置 app 实体
     * @param app App
     * @param device Device
     * @return HongTuDongLiAppReq
     */
    private HongTuDongLiAppReq setApp(App app, Device device){
        if (ObjectUtil.isNotEmpty(app)){
            return HongTuDongLiAppReq.builder()
                    .bundle(app.getBundle())
                    .name(app.getName())
                    .version(app.getVer())
                    .appstoreversion(device.getAppstore_ver())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     * @param imp Imp
     * @param slot Slot
     * @param config HongTuDongLiConfig
     * @return HongTuDongLiImpReq
     */
    private HongTuDongLiImpReq setImp(Imp imp, Slot slot, HongTuDongLiConfig config) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            HongTuDongLiImpReq htdlImp = HongTuDongLiImpReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .isdeeplink(true)
                    .isdownload(true)
                    .build();

            if (imp.getBidfloor() > 0 && imp.getRofit() > 0) {
                htdlImp.setBidfloor(imp.getBidfloor().doubleValue() + imp.getRofit().doubleValue());
            }

            if (slot.getSlotTypeId() != 5) {
                HongTuDongLiNativeReq htdlNative = new HongTuDongLiNativeReq();
                List<HongTuDongLiAssetReq> htdlAssets = new ArrayList<>();
                htdlAssets.add(HongTuDongLiAssetReq.builder()
                        .id(1)
                        .isrequired(0)
                        .img(HongTuDongLiAssetImgReq.builder()
                                .type(3)
                                .wmin(config.getW())
                                .hmin(config.getH())
                                .build())
                        .build());
                if (slot.getSlotTypeId() == 3 || slot.getSlotTypeId() == 2) {
                    htdlNative.setLayout(501);
                } else if (slot.getSlotTypeId() == 1) {
                    htdlNative.setLayout(502);
                } else if (slot.getSlotTypeId() == 4) {
                    htdlNative.setLayout(3);
                    htdlAssets.add(HongTuDongLiAssetReq.builder()
                            .id(htdlAssets.size() + 1)
                            .isrequired(0)
                            .title(HongTuDongLiAssetTitleReq.builder()
                                    .len(50)
                                    .build())
                            .build());
                    htdlAssets.add(HongTuDongLiAssetReq.builder()
                            .id(htdlAssets.size() + 1)
                            .isrequired(0)
                            .data(HongTuDongLiAssetDataReq.builder()
                                    .type(1)
                                    .len(100)
                                    .build())
                            .build());
                }

                htdlNative.setAssets(htdlAssets);
                htdlImp.setNativex(htdlNative);
            } else if (slot.getSlotTypeId() == 5) {
                htdlImp.setVideo(HongTuDongLiVideoReq.builder()
                        .w(imp.getW())
                        .h(imp.getH())
                        .type(2)
                        .minduration(ObjectUtil.isNotEmpty(imp.getVideo()) ? imp.getVideo().getMinduration() : null)
                        .maxduration(ObjectUtil.isNotEmpty(imp.getVideo()) ? imp.getVideo().getMaxduration() : null)
                        .mimes(imp.getMimes())
                        .build());
            }
            return htdlImp;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(HongTuDongLiReq req, HongTuDongLiRes res, BidRequest bidRequest, Slot slot) {
        HongTuDongLiBidRes ad = res.getSeatbid().getBid().get(0);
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
                .basePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice().intValue() : 0)
                .nurl(ad.getNurl())
                .build();

        Creative creative = Creative.builder()
                .clickUrl(StringUtils.hasText(ad.getTarget()) ? ad.getTarget() : StringUtils.hasText(ad.getDownload()) ? ad.getDownload() : null)
                .deeplink(ad.getDeeplink())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getApp())){
            HongTuDongLiAppRes appRes = ad.getApp();
            creative.setMd5(appRes.getMd5());
            creative.setAppIconUrl(appRes.getIcon());
            creative.setAppPkg(appRes.getPackagex());
            creative.setAppName(appRes.getName());
        }

        HongTuDongLiAdmobjectRes adm = ad.getAdmobject();
        if (ObjectUtil.isNotEmpty(adm.getVideo())){
            HongTuDongLiVideoRes videoRes = adm.getVideo();
            creative.setWidth(videoRes.getW());
            creative.setHeight(videoRes.getH());
            creative.setVideoSize(ObjectUtil.isNotEmpty(videoRes.getSize()) ? videoRes.getSize().longValue() : null);
            creative.setVideoUrl(videoRes.getUrl());
            imgs.add(videoRes.getCover());
        }else if (ObjectUtil.isNotEmpty(adm.getNativex())){
            List<HongTuDongLiAssetRes> assetRes = adm.getNativex().getAssets();
            assetRes.forEach(asset -> {
                if (ObjectUtil.isNotEmpty(asset.getTitle())){
                    creative.setTitle(asset.getTitle().getText());
                }
                if (ObjectUtil.isNotEmpty(asset.getData())){
                    creative.setTextDesc(asset.getData().getValue());
                }
                if (ObjectUtil.isNotEmpty(asset.getImg())){
                    imgs.add(asset.getImg().getUrl());
                    creative.setWidth(asset.getImg().getW());
                    creative.setHeight(asset.getImg().getH());
                }
            });
        }

        HongTuDongLiEventsRes eventsRes = ad.getEvents();
        
        tracking.add(macroSubstitution(EventTypeEnum.IMP, eventsRes.getImp_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, eventsRes.getClick_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
        
        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, eventsRes.getStart_dod_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, eventsRes.getFinish_dod_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, eventsRes.getStart_install_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, eventsRes.getFinish_install_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, eventsRes.getDeeplink_urls(), HongTuDongLiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, eventsRes.getDeeplink_furls(), HongTuDongLiMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
