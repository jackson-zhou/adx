package com.dezhong.adx.rtb.manager.baixun;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.baixun.enums.*;
import com.dezhong.adx.rtb.manager.baixun.req.BaiXunReq;
import com.dezhong.adx.rtb.manager.baixun.req.bean.*;
import com.dezhong.adx.rtb.manager.baixun.res.BaiXunRes;
import com.dezhong.adx.rtb.manager.baixun.res.bean.BaiXunBidRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Component
public class BaiXunParamAdapter extends BasicParamAdapter<BaiXunReq, BaiXunRes> {
    public BaiXunParamAdapter(){mappingResult = BaiXunMacroTypeEnum.mappingResult();
    }

    @Override
    public BaiXunReq getRequest(BidRequest bidRequest, Slot slot) {
        BaiXunReq baiXunReq = BaiXunReq.builder()
                .id(getBidId())
                .app(setApp(bidRequest.getApp()))
                .device(setDevice(bidRequest.getDevice()))
                .https(0)
                .deeplink(1)
                .build();
        for (Imp imp : bidRequest.getImp()) {
            baiXunReq.setImp(Collections.singletonList(setImp(imp, slot)));

            baiXunReq.setBidfloor(imp.getBidfloor());
            baiXunReq.setRofit(imp.getRofit());
            baiXunReq.setImpid(imp.getId());
            baiXunReq.setTagid(imp.getTagid());
            return baiXunReq;
        }
        return null;
    }

    /**
     * 手动设置  Device 实体
     * @param device Device
     * @return BaiXunDeviceReq
     */
    private BaiXunDeviceReq setDevice(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return BaiXunDeviceReq.builder()
                    .ua(device.getUa())
                    .ipv4(device.getIp())
                    .type(BaiXunDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .model_type(device.getModel())
                    .os(BaiXunOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .w(device.getW())
                    .h(device.getH())
                    .carrier(BaiXunCarrierTypeReqEnum.match(device.getCarrier()))
//                    .language(device.getLanguage())
                    .connection(BaiXunConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .imei(device.getDid())
                    .imeimd5(device.getDidmd5())
                    .idfa(device.getIdfa())
                    .idfamd5(device.getIdfamd5())
                    .idfv(device.getIdfv())
                    .mac(device.getMac())
                    .androidid(device.getDpid())
                    .androididmd5(device.getDidmd5())
                    .geo(BaiXunGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().intValue() : null)
                    .density(ObjectUtil.isNotEmpty(device.getPpi()) ? device.getPpi().floatValue() : null)
                    .oaid(device.getOaid())
                    .caid(device.getCaid())
//                    .caidversion(device.getCaid_version())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .rom_version(device.getRomv())
                    .sys_compile_ts(StringUtils.hasText(device.getSyst()) ? new BigDecimal(device.getSyst()).intValue() : null)
                    .appstore_ver(device.getAppstore_ver())
                    .hmscore(device.getHmscore())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置
     * @param app 我们自己的app实体
     * @return 想要对方的app实体
     */
    private BaiXunAppReq setApp(App app){
        if (ObjectUtil.isNotEmpty(app)){
            return BaiXunAppReq.builder()
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .ver(app.getVer())
                    .storeurl(app.getStoreurl())
                    .build();
        }
        return null;
}

    /**
     * 手动设置 imp实体
     * @param imp 我们自己的imp实体
     * @param slot 我们自己的slot实体
     * @return BaiXunImpReq
     */
    private BaiXunImpReq setImp(Imp imp, Slot slot) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            BaiXunImpReq baiXunImpReq = BaiXunImpReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .bidfloor(imp.getBidfloor() + imp.getRofit())
                    .build();
            if (slot.getSlotTypeId().equals(1) || slot.getSlotTypeId().equals(2) || slot.getSlotTypeId().equals(3)) {
                baiXunImpReq.setBanner(BaiXunBannerReq.builder()
                        .type(slot.getSlotTypeId() - 1)
                        .h(imp.getH())
                        .w(imp.getW())
//                        .mimes(CollectionUtil.isNotEmpty(imp.getMimes()) ? String.join(",", imp.getMimes()) : null)
                        .build());
            } else if (slot.getSlotTypeId().equals(4)) {
                baiXunImpReq.setNative_ad(BaiXunNativeReq.builder()
                        .title(BaiXunTitleReq.builder()
                                .required(1)
                                .len(50)
                                .build())
                        .desc(BaiXunDescReq.builder()
                                .rexquired(1)
                                .len(100)
                                .build())
                        .images(Collections.singletonList(BaiXunImageReq.builder()
                                .required(1)
                                .sn(1)
                                .build()))
                        .build());
            } else if (slot.getSlotTypeId().equals(5)) {
                if (ObjectUtil.isNotEmpty(imp.getVideo())) {
                    Video video = imp.getVideo();
                    baiXunImpReq.setVideo(BaiXunVideoReq.builder()
//                            .mimes(String.join(",", video.getMimes()))
                            .minduration(video.getMinduration())
                            .maxduration(video.getMaxduration())
                            .w(video.getW())
                            .h(video.getH())
                            .videotype(1)
                            .build());
                }
            }
            return baiXunImpReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(BaiXunReq req, BaiXunRes res, BidRequest bidRequest, Slot slot) {
        BaiXunBidRes bid = res.getSeatbid().get(0).getBid().get(0);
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
                .basePrice(ObjectUtil.isNotEmpty(bid.getPrice()) ? bid.getPrice() : 0)
                .nurl(bid.getNurl())
                .build();

        Creative creative = Creative.builder()
                .clickUrl(bid.getLanding())
                .deeplink(bid.getDeeplink())
                .build();

        if (ObjectUtil.isNotEmpty(bid.getApp())){
            creative.setAppName(bid.getApp().getName());
            creative.setAppPkg(bid.getApp().getBundle());
            creative.setAppIconUrl(bid.getApp().getIcon());
            creative.setAppVersionCode(bid.getApp().getVer());

            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, bid.getApp().getDownloadstarttrack(), BaiXunMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, bid.getApp().getDownloadtrack(), BaiXunMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, bid.getApp().getInstallstarttrack(), BaiXunMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, bid.getApp().getInstalltrack(), BaiXunMacroTypeEnum.mappingResult()));
        }

        if (ObjectUtil.isNotEmpty(bid.getBanner())){
            imgs.add(bid.getBanner().getImageurl());
            creative.setWidth(bid.getBanner().getW());
            creative.setHeight(bid.getBanner().getH());
        } else if (ObjectUtil.isNotEmpty(bid.getNative_ad())) {
            creative.setTitle(bid.getNative_ad().getTitle());
            creative.setTextDesc(bid.getNative_ad().getDesc());
            bid.getNative_ad().getImages().forEach(img -> {
                imgs.add(img.getImageurl());
                creative.setWidth(img.getW());
                creative.setHeight(img.getH());
            });
        } else if (ObjectUtil.isNotEmpty(bid.getVideo())) {
            creative.setVideoUrl(bid.getVideo().getUrl());
            creative.setDuration(bid.getVideo().getDuration());
            imgs.add(bid.getVideo().getPreimage());
            creative.setTitle(bid.getVideo().getTitle());
            creative.setTextDesc(bid.getVideo().getDesc());

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, bid.getVideo().getSkiptrack(), BaiXunMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, bid.getVideo().getPausetrack(), BaiXunMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, bid.getVideo().getStoptrack(), BaiXunMacroTypeEnum.mappingResult()));
            if (CollectionUtil.isNotEmpty(bid.getVideo().getTracks())){
                bid.getVideo().getTracks().forEach(tr -> {
                    if (tr.getPos() == 0){
                        tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, tr.getTracks(), BaiXunMacroTypeEnum.mappingResult()));
                    }else if (tr.getPos() == -1){
                        tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, tr.getTracks(), BaiXunMacroTypeEnum.mappingResult()));
                    }
                });
            }
        }
        //判断是否吊起
        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, bid.getDeeplink_track(), BaiXunMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, bid.getDeeplink_fail_track(), BaiXunMacroTypeEnum.mappingResult()));
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, bid.getImp(), BaiXunMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, bid.getClk(), BaiXunMacroTypeEnum.mappingResult()));

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    public static void main(String[] args) {
        System.out.println(100 / 25 );
        List<String> aa = new ArrayList<>();
        System.out.println(String.join(",", aa));
    }
}
