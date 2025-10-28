package com.dezhong.adx.rtb.controller.dongqiudi;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.dongqiudi.enums.*;
import com.dezhong.adx.rtb.controller.dongqiudi.req.DongQiuDiReq;
import com.dezhong.adx.rtb.controller.dongqiudi.req.bean.DongQiuDiAppReqBean;
import com.dezhong.adx.rtb.controller.dongqiudi.req.bean.DongQiuDiDeviceReqBean;
import com.dezhong.adx.rtb.controller.dongqiudi.res.bean.*;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author by cjf on 2021/05/27.
 */
public class DongQiuDiBidAdapter extends BaseBidAdapter {
    //
    //static {
    //    mappingResult = DongQiuDiMacroEnum.mappingResult();
    //}

    public static BidRequest getBidRequest(DongQiuDiReq req) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(req.getId());
        setImp(req, bidRequest);
        setDevice(req, bidRequest);
        setApp(req, bidRequest);
        return bidRequest;
    }

    private static void setImp(DongQiuDiReq req, BidRequest bidRequest) {
        List<Imp> imps = new ArrayList<>();
        req.getImps().forEach(dqdImp -> {
            Imp imp = new Imp();
            imp.setId(req.getId());
            imp.setTagid(dqdImp.getTagId());
            imp.setBidfloor(dqdImp.getBidFloor());
            if (!ObjectUtils.isEmpty(dqdImp.getBanner())) {
                Banner banner = new Banner();
                banner.setW(dqdImp.getBanner().getW());
                banner.setH(dqdImp.getBanner().getH());
                banner.setMimes(dqdImp.getBanner().getMimes());
                imp.setBanner(banner);
                req.setSlotType(DongQiuDiSlotTypeEnum.BANNER);
            }
            if (!ObjectUtils.isEmpty(dqdImp.getVideo())) {
                Video video = new Video();
                video.setH(dqdImp.getVideo().getH());
                video.setW(dqdImp.getVideo().getW());
                video.setMimes(dqdImp.getVideo().getMimes());
                video.setMaxduration(dqdImp.getVideo().getMaxDuration());
                video.setMinduration(dqdImp.getVideo().getMinDuration());
                imp.setVideo(video);
                req.setSlotType(DongQiuDiSlotTypeEnum.VIDEO);
            }
            if (!ObjectUtils.isEmpty(dqdImp.getNativex())) {
                dqdImp.getNativex().getAssets().forEach(assets -> {
                    if (!ObjectUtils.isEmpty(assets.getImg())) {
                        Banner banner = new Banner();
                        banner.setW(assets.getImg().getW());
                        banner.setH(assets.getImg().getH());
                        banner.setMimes(assets.getImg().getMimes());
                        imp.setBanner(banner);
                        req.setSlotType(DongQiuDiSlotTypeEnum.NATIVE);
                    }
                });
            }
            imps.add(imp);
        });
        bidRequest.setImp(imps);
    }

    private static void setDevice(DongQiuDiReq req, BidRequest bidRequest) {
        DongQiuDiDeviceReqBean reqDevice = req.getDevice();
        Device device = Device.builder()
                .ua(reqDevice.getUa())
                .ip(reqDevice.getIp())
                .devicetype(DongQiuDiDeviceTypeEnum.match(reqDevice.getDeviceType()))
                .make(reqDevice.getMake())
                .model(reqDevice.getModel())
                .os(DongQiuDiOsEnum.match(reqDevice.getOs()))
                .osv(reqDevice.getOsv())
                .h(reqDevice.getH())
                .w(reqDevice.getW())
                .ppi(reqDevice.getPpi())
                .dip(reqDevice.getDpi())
                .carrier(DongQiuDiCarrierEnum.match(reqDevice.getCarrier()))
                .connectiontype(DongQiuDiConnectionTypeEnum.match(reqDevice.getConnectionType()))
                .did(reqDevice.getDid())
                .didmd5(reqDevice.getDidMd5())
                .oaid(reqDevice.getOaId())
                .oaidmd5(reqDevice.getOaIdMd5())
                .dpid(reqDevice.getDpId())
                .dpidmd5(reqDevice.getDpIdMd5())
                .mac(reqDevice.getMac())
                .macmd5(reqDevice.getMacMd5())
                .idfa(reqDevice.getIfa())
                .idfamd5(reqDevice.getIfaMd5())
                .caid(reqDevice.getCaId())
                .idfv(reqDevice.getIfv())
                .imsi(reqDevice.getIbis())
                .orientation(DongQiuDiOrientationTypeEnum.match(reqDevice.getOrientation()))
                .build();

        if (reqDevice.getGeo() != null) {
            Geo geo = Geo.builder()
                    .lat(reqDevice.getGeo().getLat())
                    .lon(reqDevice.getGeo().getLon())
                    .type(reqDevice.getGeo().getCoordinate())
                    .build();
            device.setGeo(geo);
        }
        bidRequest.setDevice(device);
    }

    private static void setApp(DongQiuDiReq req, BidRequest bidRequest) {
        DongQiuDiAppReqBean reqApp = req.getApp();
        App app = App.builder()
                .id(reqApp.getId())
                .bundle(reqApp.getBundle())
                .ver(reqApp.getVer())
                .name(reqApp.getName())
                .keywords(reqApp.getKeywords())
                .build();
        bidRequest.setApp(app);
    }


    public static void getCreative(DongQiuDiBidResBean dongQiuDiBidResBean, DongQiuDiReq req, BidRequest bidRequest, BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();
        dongQiuDiBidResBean.setTarget(creative.getClickUrl());
        dongQiuDiBidResBean.setDeepLink(creative.getDeeplink());
        dongQiuDiBidResBean.setApp(getApp(creative));
        dongQiuDiBidResBean.setBanner(getBanner(creative, req));
        dongQiuDiBidResBean.setVideo(getVideo(creative, req));
        dongQiuDiBidResBean.setNativex(getNative(creative, req));
        dongQiuDiBidResBean.setEvents(getEvents(bidRequest, bidResponse));
        if (ObjectUtil.isNotEmpty(dongQiuDiBidResBean.getApp())) {
            dongQiuDiBidResBean.setActionType(2);
            dongQiuDiBidResBean.setBundle(dongQiuDiBidResBean.getApp().getPack());
            dongQiuDiBidResBean.setDemand(bidResponse.getClickposition() == 1 ? "GDT" : "");
        } else {
            dongQiuDiBidResBean.setActionType(1);
        }
    }

    private static DongQiuDiAppResBean getApp(Creative creative) {
        if (ObjectUtils.isEmpty(creative.getAppPkg())) {
            return null;
        }
        return DongQiuDiAppResBean.builder()
                .pack(creative.getAppPkg())
                .build();
    }

    private static DongQiuDiBannerResBean getBanner(Creative creative, DongQiuDiReq req) {
        if (!DongQiuDiSlotTypeEnum.BANNER.equals(req.getSlotType())) {
            return null;
        }
        return DongQiuDiBannerResBean.builder()
                .w(creative.getWidth())
                .h(creative.getHeight())
                .url(creative.getImgUrl().get(0))
                .build();
    }

    private static DongQiuDiVideResBean getVideo(Creative creative, DongQiuDiReq req) {
        if (!DongQiuDiSlotTypeEnum.VIDEO.equals(req.getSlotType())
                || ObjectUtils.isEmpty(creative.getVideoUrl())) {
            return null;
        }
        DongQiuDiVideResBean videResBean = DongQiuDiVideResBean.builder()
                .duration(creative.getDuration())
                .w(creative.getVideoWidth())
                .h(creative.getVideoHeight())
                .url(creative.getVideoUrl()).build();
        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            videResBean.setCover(DongQiuDiBannerResBean.builder()
                    .w(creative.getWidth())
                    .h(creative.getHeight())
                    .url(creative.getImgUrl().get(0))
                    .build());
        }
        return videResBean;
    }

    private static DongQiuDiNativeResBean getNative(Creative creative, DongQiuDiReq req) {
        if (!DongQiuDiSlotTypeEnum.NATIVE.equals(req.getSlotType())) {
            return null;
        }

        int id = 0;
        List<DongQiuDiAssetsResBean> assetsResBeans = new ArrayList<>();
        if (StringUtils.hasText(creative.getTitle())) {
            DongQiuDiAssetsResBean item = DongQiuDiAssetsResBean.builder()
                    .id(id)
                    .title(DongQiuDiAssetsResBean.Title.builder()
                            .text(creative.getTitle())
                            .len(creative.getTitle().length())
                            .build())
                    .build();
            id++;
            assetsResBeans.add(item);
        }
        if (StringUtils.hasText(creative.getTextDesc())) {
            DongQiuDiAssetsResBean item = DongQiuDiAssetsResBean.builder()
                    .id(id)
                    .data(DongQiuDiAssetsResBean.Datas.builder()
                            .value(creative.getTextDesc())
                            .len(creative.getTextDesc().length())
                            .build())
                    .build();
            id++;
            assetsResBeans.add(item);
        }
        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            for (String img : creative.getImgUrl()) {
                DongQiuDiAssetsResBean item = DongQiuDiAssetsResBean.builder()
                        .id(id)
                        .img(DongQiuDiAssetsResBean.Img.builder()
                                .url(img)
                                .w(creative.getWidth())
                                .h(creative.getHeight())
                                .build())
                        .build();
                id++;
                assetsResBeans.add(item);
            }
        }
        return DongQiuDiNativeResBean.builder()
                .version("1.2")
                .assets(assetsResBeans)
                .build();
    }

    private static DongQiuDiEventResBean getEvents(BidRequest bidRequest, BidResponse bidResponse) {
        DongQiuDiEventResBean eventResBean = new DongQiuDiEventResBean();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, DongQiuDiMacroEnum.mappingResult());
            // @formatter:off
            switch (item.getEvent()) {
                case IMP: eventResBean.setEls(callback); break;
                case CLICK: eventResBean.setCls(callback); break;
                case DOWN_START: eventResBean.setSdls(callback); break;
                case DOWN_END: eventResBean.setEdls(callback); break;
                case INSTALL_START: eventResBean.setSils(callback); break;
                case INSTALL_END: eventResBean.setEils(callback); break;
                case VIDEO_START: eventResBean.setSpls(callback); break;
                case VIDEO_PAUSE: eventResBean.setPpls(callback); break;
                case VIDEO_END: eventResBean.setEpls(callback); break;
                case DP_SUCC: eventResBean.setDcls(callback); break;
                case VIDEO_MUTE: eventResBean.setMpls(callback); break;
                case VIDEO_SKIP: eventResBean.setSkls(callback); break;
                case VIDEO_CLOSE: eventResBean.setCpls(callback); break;
            }
            // @formatter:on
        });
        return eventResBean;
    }
}
