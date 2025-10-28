package com.dezhong.adx.rtb.manager.dayima;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.dayima.enums.*;
import com.dezhong.adx.rtb.manager.dayima.req.DaYiMaReq;
import com.dezhong.adx.rtb.manager.dayima.req.bean.*;
import com.dezhong.adx.rtb.manager.dayima.res.bean.DaYiMaAdmRes;
import com.dezhong.adx.rtb.manager.dayima.res.bean.DaYiMaAppRes;
import com.dezhong.adx.rtb.manager.dayima.res.bean.DaYiMaBidRes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Szl
 * @date 2022/4/24 14:45
 */
@Slf4j
@Component
public class DaYiMaParamAdapter extends BasicParamAdapter<DaYiMaReq, DaYiMaBidRes> {

    public DaYiMaParamAdapter() {
        mappingResult = DaYiMaMacroTypeEnum.mappingResult();
    }

    @Override
    public DaYiMaReq getRequest(BidRequest bidRequest, Slot slot) {
        for (Imp imp : bidRequest.getImp()) {
            // 没带价格不请求
//            if (imp.getBidfloor() == 0 || imp.getRofit() == 0) {
//                continue;
//            }
            DaYiMaReq daYiMaReq = DaYiMaReq.builder()
                    .reqid(getBidId())
                    .ver("1.1.6")
                    .app(setApp(bidRequest.getApp(), slot))
                    .imps(setImpression(imp, slot))
                    .device(setDevice(bidRequest.getDevice()))
//                    .device()
                    .build();
            daYiMaReq.setBidfloor(imp.getBidfloor());
            daYiMaReq.setRofit(imp.getRofit());
            daYiMaReq.setImpid(imp.getId());
            daYiMaReq.setTagid(imp.getTagid());

            return daYiMaReq;
        }
        return null;
    }

    /**
     * 手动设置 setImpression
     *
     * @param imp  Imp
     * @param slot Slot
     * @return DaYiMaImpressionReq
     */
    private DaYiMaImpressionReq setImpression(Imp imp, Slot slot) {
        if (ObjectUtils.isNotEmpty(imp)) {
            return DaYiMaImpressionReq.builder()
                    .impid(getBidId())
                    .bidfloor(imp.getBidfloor().doubleValue() + imp.getRofit().doubleValue())
                    .native_ad(
                            DaYiMaNative_adReq.builder()
                                    .spaceid(slot.getDspSlotCode())
                                    .h(imp.getH())
                                    .w(imp.getW())
                                    .build()
                    )
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 setApp
     *
     * @param app  App
     * @param slot Slot
     * @return DaYiMaAppReq
     */
    private DaYiMaAppReq setApp(App app, Slot slot) {
        if (ObjectUtils.isNotEmpty(app)) {
            String regEx = "[^0-9]";
            Pattern p = Pattern.compile(regEx);
            Matcher m = p.matcher(app.getVer());

            return DaYiMaAppReq.builder()
                    .appid(slot.getDspSlotExt())
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .ver(Integer.parseInt(m.replaceAll("").trim()))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device
     *
     * @return DaYiMaDeviceReq
     */
    private DaYiMaDeviceReq setDevice(Device device) {
        if (ObjectUtils.isNotEmpty(device)) {
            return DaYiMaDeviceReq.builder()
                    .w(device.getW())
                    .h(device.getH())
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .geo(
                            DaYiMaGeoReq.builder()
                                    .lat(Double.parseDouble(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                                    .lon(Double.parseDouble(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                                    .build()
                    )
                    .did(device.getDid())
                    .didmd5(device.getDidmd5())
                    .dpid(device.getDpid())
                    .dpidmd5(device.getDpidmd5())
                    .oaid(device.getOaid())
//                    .vaid()
                    .mac(device.getMac())
                    .macmd5(device.getMacmd5())
                    .ifa(device.getIdfa())
                    .ifamd5(device.getIdfamd5())
                    .make(device.getMake())
                    .model(device.getModel())
                    .brand(device.getMake())
                    .imsi(device.getImsi())
                    .os(DaYiMaOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .carrier(DaYiMaCarrierTypeReqEnum.match(device.getCarrier()))
                    .bootMark(device.getBootmark())
                    .updateMark(device.getUpdatemark())
                    .connectiontype(DaYiMaConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .devicetype(DaYiMaDeviceTypeEnum.match(device.getDevicetype()))
                    .ppi(device.getPpi())
                    .density(ObjectUtils.isNotEmpty(device.getDip()) ? device.getDip().intValue() : 0)
                    .verCodeOfAG(device.getAppstore_ver())
                    .verCodeOfHms(device.getHmscore())
                    .build();
        }
        return null;
    }



    @Override
    public BidResponse getResponse(DaYiMaReq daYiMaReq, DaYiMaBidRes bid, BidRequest bidRequest, Slot slot) {
        DaYiMaAdmRes ad = bid.getAdms().get(0);
        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(daYiMaReq.getImpid())
                .tagid(daYiMaReq.getTagid())
                .slot(slot)
                .rofit(daYiMaReq.getRofit())
                .bidPrice(daYiMaReq.getBidfloor())
                .basePrice(bid.getPrice().intValue())
                .nurl(bid.getNurl())
                .crid(ad.getAdmid())
                .build();

        //此处用实例化，后面还会继续用到
        Creative creative = new Creative();

        creative.setTitle(ad.getTitle());
        creative.setTextDesc(ad.getDesc());
        if (StringUtils.hasText(ad.getClick_url())) {
            creative.setClickUrl(ad.getClick_url());
        } else if (StringUtils.hasText(ad.getDownloadUrl())) {
            creative.setClickUrl(ad.getDownloadUrl());
        }
        creative.setDeeplink(ad.getDpl_url());
        DaYiMaAppRes app = ad.getAppInfo();
        if (ObjectUtils.isNotEmpty(app)) {
            creative.setAppName(app.getAppName() == null ? "" : app.getAppName());
            creative.setAppPkg(app.getPackageName() == null ? "" : app.getPackageName());
            creative.setAppVersionCode(app.getAppVersion() == null ? "" : app.getAppVersion());
            creative.setAppIconUrl(app.getIconImage() == null ? "" : app.getIconImage());
            creative.setAppPublisher(app.getAppDeveloper() == null ? "" : app.getAppDeveloper());
            creative.setAppUserRights(app.getAppAuthority() == null ? "" : app.getAppAuthority());
            creative.setAppPrivacyAgreement(app.getAppPrivacyAgreement() == null ? "" : app.getAppPrivacyAgreement());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImp_trackers(), DaYiMaMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClk_trackers(), DaYiMaMacroTypeEnum.mappingResult()));

        //判断是否吊起
        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDp_trackers(), DaYiMaMacroTypeEnum.mappingResult()));
        }

        //判断是否下载累
        if (CollectionUtil.isNotEmpty(ad.getDownload_trackers())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownload_trackers(), DaYiMaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownloaded_trackers(), DaYiMaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstalled_trackers(), DaYiMaMacroTypeEnum.mappingResult()));
        }

        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            imgs.addAll(ad.getImages());
            creative.setWidth(ad.getImageWidth());
            creative.setHeight(ad.getImageHeight());
        } else if (StringUtils.hasText(ad.getVideo_url())) {
            creative.setVideoUrl(ad.getVideo_url());
            creative.setDuration(ad.getDuration());
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
