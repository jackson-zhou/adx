package com.dezhong.adx.rtb.manager.xiantui;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.xiantui.enums.*;
import com.dezhong.adx.rtb.manager.xiantui.req.XianTuiReq;
import com.dezhong.adx.rtb.manager.xiantui.req.bean.*;
import com.dezhong.adx.rtb.manager.xiantui.res.XianTuiRes;
import com.dezhong.adx.rtb.manager.xiantui.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Component
public class XianTuiPatamAdapter extends BasicParamAdapter<XianTuiReq, XianTuiRes> {

    public XianTuiPatamAdapter() {
        mappingResult = XianTuiMacroTypeEnum.mappingResult();
    }

    @Override
    public XianTuiReq getRequest(BidRequest bidRequest, Slot slot) {
        XianTuiReq xianTuiReq = XianTuiReq.builder()
                .id(getBidId())
                .app(setApp(bidRequest.getApp(), bidRequest.getDevice()))
                .device(setDevice(bidRequest.getDevice()))
                .build();

        for (Imp imp : bidRequest.getImp()) {
            xianTuiReq.setImp(Collections.singletonList(setImp(imp, slot)));

            xianTuiReq.setBidfloor(imp.getBidfloor());
            xianTuiReq.setRofit(imp.getRofit());
            xianTuiReq.setImpid(imp.getId());
            xianTuiReq.setTagid(imp.getTagid());
            return xianTuiReq;
        }
        return null;
    }

    /**
     * 手动设置 设备
     *
     * @param device Device
     * @return XianTuiDeviceReq
     */
    private XianTuiDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return XianTuiDeviceReq.builder()
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .geo(XianTuiGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .devicetype(XianTuiDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .os(XianTuiOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .h(device.getH())
                    .w(device.getW())
                    .carrier(XianTuiCarrierTypeReqEnum.match(device.getCarrier()))
                    .connectiontype(XianTuiConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .imei(device.getDid())
                    .imeimd5(device.getDidmd5())
                    .androidid(device.getDpid())
                    .androidmd5(device.getDpidmd5())
                    .idfa(device.getIdfa())
                    .idfamd5(device.getIdfamd5())
                    .imsi(device.getImsi())
                    .oaid(device.getOaid())
                    .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().intValue() : 0)
                    .romversion(device.getRomv())
                    .syscompilingtime(device.getSyst())
                    .ssid(device.getSsid())
                    .wifimac(device.getMac())
                    .ppi(device.getPpi())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .sys_memory_size(ObjectUtil.isNotEmpty(device.getMem_total()) ? (int) (device.getMem_total() / 1024 / 1024 / 1204) : 0)
                    .sys_disk_size(ObjectUtil.isNotEmpty(device.getDisk_total()) ? (int) (device.getDisk_total() / 1024 / 1024 / 1024) : 0)
                    .sys_cpu_num(device.getCpu_num())
                    .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : 0)
                    .open_udid(device.getOpenudid())
                    .build();
        }
        return null;
    }

    /**
     * 手动 设置 app实体
     *
     * @param app App
     * @return XianTuiAppReq
     */
    private XianTuiAppReq setApp(App app, Device device) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(device)) {
            return XianTuiAppReq.builder()
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .domain(app.getBundle())
                    .ver(app.getVer())
                    .hms_core_ver(device.getHmscore())
                    .app_market_ver(device.getAppstore_ver())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param imp
     * @param slot
     * @return
     */
    private XianTuiImpReq setImp(Imp imp, Slot slot) {
        if (ObjectUtil.isNotEmpty(imp)) {
            XianTuiImpReq impReq = XianTuiImpReq.builder()
                    .tagid(slot.getDspSlotCode())
                    .id(imp.getId())
                    .build();
            if (ObjectUtil.isNotEmpty(imp.getBidfloor()) && imp.getBidfloor() > 0) {
                impReq.setBidinfo(XianTuiBidInfoReq.builder()
                        .bidtype(0)
                        .bidfloor(imp.getBidfloor() + imp.getRofit())
                        .build());
            }
            return impReq;
//            List<XiaoDuImpReq> impReqs = new ArrayList<>();
//            XianTuiImpReq xianTuiImpReq = XianTuiImpReq.builder()
//                    .id(imp.getId())
//                    .tagid(String.valueOf(imp.getTagid()))
//                    .build();
//            if (Objects.nonNull(imp.getBanner()) || Objects.nonNull(imp.getVideo())) {
//                if (slot.getSlotTypeId() == 1) {
//                    Banner banner = imp.getBanner();
//                    xianTuiImpReq.setBanner(XianTuiBannerReq.builder()
//                            .h(banner.getH())
//                            .w(banner.getW())
//                            .wmax(banner.getWmax())
//                            .wmin(banner.getWmin())
//                            .hmax(banner.getHmax())
//                            .hmin(banner.getHmin())
//                            .mimes(banner.getMimes())
//                            .slottype(2)
//                            .build());
//                } else if (slot.getSlotTypeId() == 5) {
//                    Video video = imp.getVideo();
//                    xianTuiImpReq.setVideo(XianTuiVideoReq.builder()
//                                    .w(video.getW())
//                                    .h(video.getH())
//                                    .minduration(video.getMinduration())
//                                    .maxduration(video.getMaxduration())
//                                    .mimes(video.getMimes())
//
//                                    .startdelay(4)
//                            .build());
//                }
//            }

        }
        return null;
    }

    @Override
    public BidResponse getResponse(XianTuiReq req, XianTuiRes res, BidRequest bidRequest, Slot slot) {
        XianTuiBidRes bid = res.getSeatbid().get(0).getBid().get(0);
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
                .build();

        Creative creative = new Creative();
        if (ObjectUtil.isNotEmpty(bid.getAdm())) {
            XianTuiAdmRes adm = bid.getAdm();
            creative.setWidth(adm.getW());
            creative.setHeight(adm.getH());
            creative.setClickUrl(StringUtils.hasText(adm.getLandingpage()) ? adm.getLandingpage() : StringUtils.hasText(adm.getDownloadurl()) ? adm.getDownloadurl() : "");
            creative.setTitle(adm.getTitle());
            creative.setTextDesc(adm.getDesc());
            creative.setDeeplink(adm.getDeeplink());

            imgs.add(adm.getAsseturl());

            tracking.add(macroSubstitution(EventTypeEnum.IMP, transformationEvent(adm.getImptrackers()), XianTuiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, transformationEvent(adm.getClicktrackers()), XianTuiMacroTypeEnum.mappingResult()));

            //判断是否dp吊起
            if (StringUtils.hasText(creative.getDeeplink())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, transformationEvent(adm.getDeeplinktrackers()), XianTuiMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, transformationEvent(adm.getDeeplinkfail()), XianTuiMacroTypeEnum.mappingResult()));
            }

            //判断是否下载类
            if (ObjectUtil.isNotEmpty(adm.getDownloadtrackers())) {
                setTracking(adm.getDownloadtrackers(), tracking);
            }
        } else if (ObjectUtil.isNotEmpty(bid.getAdmnative())) {
            XianTuiAdmNativeRes admnative = bid.getAdmnative();
            creative.setClickUrl(admnative.getLandingpage());
            if (CollectionUtil.isNotEmpty(admnative.getAssets())) {
                admnative.getAssets().forEach(assets -> {
                    if (ObjectUtil.isNotEmpty(assets.getTitle()) && StringUtils.hasText(assets.getTitle().getText())) {
                        creative.setTitle(assets.getTitle().getText());
                    } else if (ObjectUtil.isNotEmpty(assets.getData()) && StringUtils.hasText(assets.getData().getValue())) {
                        creative.setTextDesc(assets.getData().getValue());
                    } else if (ObjectUtil.isNotEmpty(assets.getImg())) {
                        XianTuiImageRes image = assets.getImg();
                        creative.setWidth(image.getW());
                        creative.setHeight(image.getH());
                        imgs.add(image.getUrl());
                    } else if (ObjectUtil.isNotEmpty(assets.getVideo())) {
                        XianTuiVideoRes video = assets.getVideo();
                        creative.setVideoUrl(video.getUrl());
                        creative.setVideoWidth(video.getW());
                        creative.setVideoHeight(video.getH());
                        creative.setDuration(video.getDuration());
                    } else if (ObjectUtil.isNotEmpty(assets.getLink())) {
                        setLinkAdapter(admnative.getLink(), creative, tracking);
                    }
                });
            }
            tracking.add(macroSubstitution(EventTypeEnum.IMP, transformationEvent(admnative.getImptrackers()), XianTuiMacroTypeEnum.mappingResult()));
            if (ObjectUtil.isNotEmpty(admnative.getLink())) {
                setLinkAdapter(admnative.getLink(), creative, tracking);
            }
        }else if (ObjectUtil.isNotEmpty(bid.getAdmvideo())){
            XianTuiAdmVideoRes videoRes = bid.getAdmvideo();
            creative.setVideoUrl(videoRes.getUrl());
            creative.setVideoWidth(videoRes.getW());
            creative.setVideoHeight(videoRes.getH());
            creative.setDuration(videoRes.getDuration());
            creative.setClickUrl(StringUtils.hasText(videoRes.getLandingpage()) ? videoRes.getLandingpage() : StringUtils.hasText(videoRes.getDownloadurl()) ? videoRes.getDownloadurl() : "");
            creative.setDeeplink(videoRes.getDeeplink());
            creative.setTitle(videoRes.getTitle());
            creative.setTextDesc(videoRes.getDesc());

            tracking.add(macroSubstitution(EventTypeEnum.IMP, transformationEvent(videoRes.getImptrackers()), XianTuiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, transformationEvent(videoRes.getClicktrackers()), XianTuiMacroTypeEnum.mappingResult()));

            //判断是否dp吊起
            if (StringUtils.hasText(creative.getDeeplink())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, transformationEvent(videoRes.getDeeplinktrackers()), XianTuiMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, transformationEvent(videoRes.getDeeplinkfail()), XianTuiMacroTypeEnum.mappingResult()));
            }

            //判断是否下载
            if (ObjectUtil.isNotEmpty(videoRes.getDownloadtrackers())){
                setTracking(videoRes.getDownloadtrackers(), tracking);
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    /**
     * 适配预算的Link
     */
    private void setLinkAdapter(XianTuiLinkRes link, Creative creative, List<Track> tracks) {
        if (!StringUtils.hasText(creative.getClickUrl())) {
            creative.setClickUrl(StringUtils.hasText(link.getUrl()) ? link.getUrl() : StringUtils.hasText(link.getDownloadurl()) ? link.getDownloadurl() : "");
        }
        creative.setDeeplink(link.getDeeplink());

        tracks.add(macroSubstitution(EventTypeEnum.CLICK, transformationEvent(link.getClicktrackers()), XianTuiMacroTypeEnum.mappingResult()));
        //判断是否dp吊起
        if (StringUtils.hasText(creative.getDeeplink())) {
            tracks.add(macroSubstitution(EventTypeEnum.DP_SUCC, transformationEvent(link.getDeeplinktrackers()), XianTuiMacroTypeEnum.mappingResult()));
            tracks.add(macroSubstitution(EventTypeEnum.DP_FAIL, transformationEvent(link.getDeeplinkfail()), XianTuiMacroTypeEnum.mappingResult()));
        }

        //判断是否下载类
        if (ObjectUtil.isNotEmpty(link.getDownloadtrackers())) {
            setTracking(link.getDownloadtrackers(), tracks);
        }
    }

    /**
     * 通用适配 下载类 上报事件
     *
     * @param xddlt  XiaoDuDownloadTrackersRes
     * @param tracks List<Track>
     */
    private void setTracking(XianTuiDownloadTrackerRes xddlt, List<Track> tracks) {
        //判断下载类是否为空
        if (ObjectUtil.isNotEmpty(xddlt)) {
            tracks.add(macroSubstitution(EventTypeEnum.DOWN_START, transformationEvent(xddlt.getStartdownload()), XianTuiMacroTypeEnum.mappingResult()));
            tracks.add(macroSubstitution(EventTypeEnum.DOWN_END, transformationEvent(xddlt.getFinishdownload()), XianTuiMacroTypeEnum.mappingResult()));
            tracks.add(macroSubstitution(EventTypeEnum.INSTALL_START, transformationEvent(xddlt.getStartinstall()), XianTuiMacroTypeEnum.mappingResult()));
            tracks.add(macroSubstitution(EventTypeEnum.INSTALL_END, transformationEvent(xddlt.getFinishinstall()), XianTuiMacroTypeEnum.mappingResult()));
        }
    }

    /**
     * 将预算的上报事件转化为我们的上报事件
     *
     * @param trus List<XianTuiTrackingUrlRuleRes>
     * @return List<String>
     */
    private List<String> transformationEvent(List<XianTuiTrackingUrlRuleRes> trus) {
        List<String> track = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(trus)) {
            trus.forEach(url -> track.add(url.getUrl()));
        }
        return track;
    }
}
