package com.dezhong.adx.rtb.manager.meiyue;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.meiyue.enums.MeiYueCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.meiyue.enums.MeiYueConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.meiyue.enums.MeiYueMacroTypeEnum;
import com.dezhong.adx.rtb.manager.meiyue.enums.MeiYueOsTypeEnum;
import com.dezhong.adx.rtb.manager.meiyue.req.MeiYueReq;
import com.dezhong.adx.rtb.manager.meiyue.req.bean.*;
import com.dezhong.adx.rtb.manager.meiyue.res.MeiYueRes;
import com.dezhong.adx.rtb.manager.meiyue.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/3/24 10:58.
 */
@Component
public class MeiYueParamAdapter extends BasicParamAdapter<MeiYueReq, MeiYueRes> {
    public MeiYueParamAdapter() {
        mappingResult = MeiYueMacroTypeEnum.mappingResult();
    }

    @Override
    public MeiYueReq getRequest(BidRequest bidRequest, Slot slot) {
        MeiYueConfig meiYueConfig = JSON.parseObject(slot.getDspSlotExt(), MeiYueConfig.class);
        MeiYueReq meiYueReq = MeiYueReq.builder()
                .id(getBidId())
                .app(setApp(bidRequest.getApp(), meiYueConfig))
                .device(setDevice(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            meiYueReq.setImp(Collections.singletonList(setImp(slot, imp, meiYueConfig)));

            meiYueReq.setBidfloor(imp.getBidfloor());
            meiYueReq.setRofit(imp.getRofit());
            meiYueReq.setImpid(imp.getId());
            meiYueReq.setTagid(imp.getTagid());
            return meiYueReq;
        }
        return null;
    }

    private MeiYueDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return MeiYueDeviceReq.builder()
                    .ua(device.getUa())
                    .did(device.getDid())
                    .didmd5(device.getDidmd5())
                    .mac(device.getMac())
                    .macmd5(device.getMacmd5())
                    .oaid(device.getOaid())
                    .vaid(device.getIdfv())
                    .ifa(device.getIdfa())
                    .ip(device.getIp())
                    .make(device.getMake())
                    .model(device.getModel())
                    .os(MeiYueOsTypeEnum.match(device.getOs()))
                    .osav(device.getOsv())
                    .h(ObjectUtil.isNotEmpty(device.getH()) ? device.getH() : 0)
                    .w(ObjectUtil.isNotEmpty(device.getW()) ? device.getW() : 0)
                    .connectiontype(MeiYueConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .ppi(device.getPpi())
                    .carrier(MeiYueCarrierTypeReqEnum.match(device.getCarrier()))
                    .language(device.getLanguage())
                    .geo(MeiYueGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .bootmark(device.getBootmark())
                    .updatemark(device.getUpdatemark())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app          App
     * @param meiYueConfig MeiYueConfig
     * @return MeiYueAppReq
     */
    private MeiYueAppReq setApp(App app, MeiYueConfig meiYueConfig) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(meiYueConfig)) {
            return MeiYueAppReq.builder()
                    .id(meiYueConfig.getAppid())
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .ver(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param slot         Slot
     * @param imp          Imp
     * @param meiYueConfig MeiYueConfig
     * @return MeiYueImpReq
     */
    private MeiYueImpReq setImp(Slot slot, Imp imp, MeiYueConfig meiYueConfig) {
        if (ObjectUtil.isNotEmpty(slot) && ObjectUtil.isNotEmpty(imp)) {
            MeiYueImpReq impReq = MeiYueImpReq.builder()
                    .id("1")
                    .tagid(slot.getDspSlotCode())
                    .build();
            if (imp.getBidfloor() != null && imp.getRofit() != null) {
                impReq.setBidfloor((float) (imp.getBidfloor() + imp.getRofit()));
            }

            if (slot.getDspSlotTypeId().equals(1) || slot.getDspSlotTypeId().equals(2) || slot.getDspSlotTypeId().equals(3)) {
                impReq.setBanner(MeiYueBannerReq.builder()
                        .h(meiYueConfig.getHeight())
                        .w(meiYueConfig.getWidth())
                        .build());
            } else if (slot.getDspSlotTypeId().equals(4)) {
                impReq.setNativex(MeiYueNativeReq.builder()
                        .h(meiYueConfig.getHeight())
                        .w(meiYueConfig.getWidth())
                        .build());
            } else if (slot.getDspSlotTypeId().equals(5)) {
                impReq.setVideo(MeiYueVideoReq.builder()
                        .h(meiYueConfig.getHeight())
                        .w(meiYueConfig.getWidth())
                        .build());
            }
            return impReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(MeiYueReq req, MeiYueRes res, BidRequest bidRequest, Slot slot) {
        MeiYueBidRes ad = res.getSeatbid().get(0).getBid().get(0);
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
                .clickUrl(ad.getTargetUrl())
                .deeplink(ad.getDeepLink())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getApp())) {
            creative.setAppName(ad.getApp().getName());
            creative.setAppPkg(ad.getApp().getBundle());
        }
        if (ObjectUtil.isNotEmpty(ad.getBanner())) {
            MeiYueBannerRes bannerRes = ad.getBanner();
            if (bannerRes.getType() == 1 || StringUtils.hasText(bannerRes.getImg())) {
                imgs.add(bannerRes.getImg());
                creative.setWidth(bannerRes.getW());
                creative.setHeight(bannerRes.getH());
            } else {
                creative.setVideoUrl(bannerRes.getVideo());
                creative.setVideoWidth(bannerRes.getW());
                creative.setVideoHeight(bannerRes.getH());
                creative.setDuration(bannerRes.getDuration());
            }
        } else if (ObjectUtil.isNotEmpty(ad.getNativex())) {
            MeiYueNativeRes nativeRes = ad.getNativex();
            if (nativeRes.getType() == 1 || ObjectUtil.isNotEmpty(nativeRes.getImgs())) {
                nativeRes.getImgs().forEach(img -> {
                    imgs.add(img.getUrl());
                    creative.setWidth(img.getW());
                    creative.setHeight(img.getH());
                });
                creative.setTitle(nativeRes.getTitle());
                creative.setTextDesc(nativeRes.getDesc());
            } else {
                setVideo(creative, ad.getVideo(), imgs);
            }
        } else {
            setVideo(creative, ad.getVideo(), imgs);
        }

        if (ObjectUtil.isNotEmpty(ad.getEvents())) {
            MeiYueEventsRes eventsRes = ad.getEvents();
            tracking.add(macroSubstitution(EventTypeEnum.IMP, eventsRes.getImp(), MeiYueMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, eventsRes.getClk(), MeiYueMacroTypeEnum.mappingResult()));
            //判断是否dp链接
            if (StringUtils.hasText(creative.getDeeplink())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, eventsRes.getDp(), MeiYueMacroTypeEnum.mappingResult()));
            }
            //判断是否下载地址
            if (StringUtils.hasText(creative.getAppPkg())) {
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, eventsRes.getDlstart(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, eventsRes.getDlend(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, eventsRes.getIststart(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, eventsRes.getIstend(), MeiYueMacroTypeEnum.mappingResult()));
            }
            if (StringUtils.hasText(creative.getVideoUrl())) {
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, eventsRes.getVstart(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, eventsRes.getVend(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, eventsRes.getV25(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, eventsRes.getV50(), MeiYueMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, eventsRes.getV75(), MeiYueMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private void setVideo(Creative creative, MeiYueVideoRes videoRes, List<String> imgs) {
        creative.setVideoUrl(videoRes.getUrl());
        creative.setVideoWidth(videoRes.getW());
        creative.setVideoHeight(videoRes.getH());
        creative.setDuration(videoRes.getDuration());
        if (ObjectUtil.isNotEmpty(videoRes.getCover())) {
            imgs.add(videoRes.getCover().getUrl());
        }
    }
}
