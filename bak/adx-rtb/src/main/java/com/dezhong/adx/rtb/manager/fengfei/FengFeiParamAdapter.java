package com.dezhong.adx.rtb.manager.fengfei;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.fengfei.enums.*;
import com.dezhong.adx.rtb.manager.fengfei.req.FengFeiReq;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiDealReq;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiDeviceReq;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiImpReq;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiUserReq;
import com.dezhong.adx.rtb.manager.fengfei.res.FengFeiRes;
import com.dezhong.adx.rtb.manager.fengfei.res.bean.FengFeiAdRes;
import com.dezhong.adx.rtb.manager.fengfei.res.bean.FengFeiBidDealRes;
import com.dezhong.adx.rtb.manager.fengfei.res.bean.FengFeiCreativeRes;

import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by szl on 2022/11/21 10:32.
 */
@Component
public class FengFeiParamAdapter extends BasicParamAdapter<FengFeiReq, FengFeiRes> {
    public FengFeiParamAdapter() {
        mappingResult = FengFeiMacroTypeEnum.mappingResult();
    }

    @Override
    public FengFeiReq getRequest(BidRequest bidRequest, Slot slot) {
        App app = bidRequest.getApp();
        FengFeiReq fengFeiReq = FengFeiReq.builder()
                .appid(slot.getDspSlotExt())
                .appver(app.getVer())
                .secure(0)
                .device(setDevice(bidRequest.getDevice()))
                .user(FengFeiUserReq.builder().id(bidRequest.getUserId()).build())
                .build();

        for (Imp imp : bidRequest.getImp()) {
            fengFeiReq.setImps(Collections.singletonList(setImp(imp, slot)));
            fengFeiReq.setBidfloor(imp.getBidfloor());
            fengFeiReq.setRofit(imp.getRofit());
            fengFeiReq.setImpid(imp.getId());
            fengFeiReq.setTagid(imp.getTagid());
            return fengFeiReq;
        }
        return null;
    }

    /**
     * 手动设置 Device实体
     *
     * @param device Device
     * @return Device
     */
    private FengFeiDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return FengFeiDeviceReq.builder()
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .devicetype(FengFeiDeviceTypeEnum.match(device.getDevicetype()))
                    .oaid(device.getOaid())
                    .imei(device.getDid())
                    .imeimd5(device.getDidmd5())
                    .ifa(StringUtils.hasText(device.getIdfa()) ? device.getIdfa().toUpperCase(Locale.ROOT) : null)
                    .dpid(device.getDpid())
                    .dpidmd5(device.getDpidmd5())
                    .mac(device.getMac())
                    .connectiontype(FengFeiConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .carrier(FengFeiCarrierTypeReqEnum.match(device.getCarrier()))
                    .make(device.getMake())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .os(FengFeiOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
//                    .osr(device.getOsl())
                    .h(device.getH())
                    .w(device.getW())
                    .ppi(device.getPpi())
                    .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                    .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                    .ostimezone(device.getTime_zone())
                    .syscpmtime(StringUtils.hasText(device.getSyst()) ? Long.parseLong(device.getSyst()) : 0L)
                    .startuptime(StringUtils.hasText(device.getDevice_start_sec()) ? Long.parseLong(device.getDevice_start_sec()) : 0L)
                    .cpunum(device.getCpu_num())
                    .disktotal(device.getDisk_total())
                    .memtotal(device.getMem_total())
                    .ssid(device.getSsid())
                    .idfv(device.getIdfv())
                    .update_mark(device.getUpdatemark())
                    .boot_mark(device.getBootmark())
                    .verCodeOfAG(device.getAppstore_ver())
                    .vivostorever(device.getAppstore_ver())
                    .verCodeOfHms(device.getHmscore())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return FengFeiImpReq
     */
    private FengFeiImpReq setImp(Imp imp, Slot slot) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            FengFeiImpReq impReq = FengFeiImpReq.builder()
                    .adid(slot.getDspSlotCode())
                    .build();
            if (imp.getBidfloor() > 0 && imp.getRofit() > 0) {
                impReq.setDeal(FengFeiDealReq.builder()
                        .bidfloor(imp.getBidfloor() + imp.getRofit())
                        .build());
            }
            return impReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(FengFeiReq req, FengFeiRes res, BidRequest bidRequest, Slot slot) {
        FengFeiAdRes ad = res.getAds().get(0);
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

        if (ObjectUtil.isNotEmpty(ad.getBiddeal())) {
            FengFeiBidDealRes bid = ad.getBiddeal();
            bidResponse.setNurl(bid.getNurl());
            bidResponse.setBasePrice(bid.getPrice());
        }

        FengFeiCreativeRes adm = ad.getCreative();

        Creative creative = Creative.builder()
                .height(adm.getH())
                .width(adm.getW())
                .clickUrl(adm.getClickthrough())
                .deeplink(adm.getDplurl())
                .title(adm.getTitle())
                .textDesc(adm.getDesc())
                .appPkg(adm.getBundle())
                .appPublisher(adm.getDeveloperName())
                .appVersionCode(adm.getAppVersion())
                .appUserRights(adm.getAppPrivacyPolicyUrl())
                .appPrivacyAgreement(adm.getAppPermissionUrl())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getMurls(), FengFeiMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getAcurls(), FengFeiMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getAppPkg())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, adm.getDsurls(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, adm.getDcurls(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, adm.getInstallstarturls(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, adm.getInstalledurls(), FengFeiMacroTypeEnum.mappingResult()));
        }
        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, adm.getDpsurls(), FengFeiMacroTypeEnum.mappingResult()));
        }

        if (CollectionUtil.isNotEmpty(adm.getImgs())){
            imgs.addAll(adm.getImgs());
        }else if (ObjectUtil.isNotEmpty(adm.getVideo())){
            creative.setVideoUrl(adm.getVideo().getVideo_url());
            creative.setDuration(StringUtils.hasText(adm.getVideo().getVideo_time()) ? Integer.parseInt(adm.getVideo().getVideo_time()) : 0);
            imgs.add(adm.getVideo().getCover_url());

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, adm.getVideo().getVideo_begin(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, adm.getVideo().getFirst_quartile_urls(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, adm.getVideo().getMid_point_urls(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, adm.getVideo().getThird_quartile_urls(), FengFeiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, adm.getVideo().getVideo_end(), FengFeiMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
