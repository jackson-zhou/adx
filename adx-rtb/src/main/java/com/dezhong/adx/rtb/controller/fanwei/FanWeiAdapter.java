package com.dezhong.adx.rtb.controller.fanwei;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.fanwei.enums.FanWeiMacroEnum;
import com.dezhong.adx.rtb.controller.fanwei.enums.FanWeiMatchObject;
import com.dezhong.adx.rtb.controller.fanwei.req.FanWeiReq;
import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiDealReq;
import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiDeviceReq;
import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiImpReq;
import com.dezhong.adx.rtb.controller.fanwei.res.FanWeiRes;
import com.dezhong.adx.rtb.controller.fanwei.res.bean.*;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @author by szl on 2023/3/7 11:19.
 */
@Component
public class FanWeiAdapter extends BaseBidAdapter {
    public static DoubleClickCrypto.Price clickCrypto = null;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.fanWeiEkey, BidConfigure.fanWeiIkey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static BidRequest getBidRequest(FanWeiReq req, Map<String, Integer> mapSlotId) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(getBidId());
        setImp(req, bidRequest, mapSlotId);
        setApp(req, bidRequest);
        setDevice(req, bidRequest);
        bidRequest.setTest(1);
        return bidRequest;
    }

    /**
     * 手动设置 Device实体
     *
     * @param req        FanWeiReq
     * @param bidRequest BidRequest
     */
    private static void setDevice(FanWeiReq req, BidRequest bidRequest) {
        if (ObjectUtil.isNotEmpty(req.getDevice())) {
            FanWeiDeviceReq rtbDevice = req.getDevice();
            bidRequest.setDevice(Device.builder()
                    .ip(req.getIp())
                    .ua(req.getUa())
                    .os(FanWeiMatchObject.matchOsType(rtbDevice.getOs()))
                    .oaid(rtbDevice.getOaid())
                    .did(rtbDevice.getImei())
                    .didmd5(rtbDevice.getImei_md5())
                    .dpid(rtbDevice.getAndroid_id())
                    .dpidmd5(rtbDevice.getAndroid_id_md5())
                    .idfa(rtbDevice.getIdfa())
                    .idfamd5(rtbDevice.getIdfa_md5())
                    .mac(rtbDevice.getMac())
                    .macmd5(rtbDevice.getMac_md5())
                    .make(rtbDevice.getVendor())
                    .model(rtbDevice.getModel())
                    .osv(rtbDevice.getOsv())
                    .osl(matchOsl(rtbDevice.getOsv()))
                    .connectiontype(FanWeiMatchObject.matchConnectionType(rtbDevice.getNet()))
                    .carrier(FanWeiMatchObject.carrierType(rtbDevice.getOperator()))
                    .w(rtbDevice.getWidth())
                    .h(rtbDevice.getHeight())
                    .geo(Geo.builder()
                            .lat(rtbDevice.getLat())
                            .lon(rtbDevice.getLng())
                            .build())
                    .caid(rtbDevice.getCaid())
                    .caid_version(rtbDevice.getCaid_version())
                    .bootmark(rtbDevice.getBoot_mark())
                    .updatemark(rtbDevice.getUpdate_mark())
                    .oaidmd5(rtbDevice.getOaid_md5())
                    //.bootmark(rtbDevice.getBoot_time())
                    //        .updatemark(rtbDevice.getUpdate_time())
                    .updatemark(rtbDevice.getUpdate_mark())
                    .appstore_ver(rtbDevice.getVercode_ag())
                    .hmscore(rtbDevice.getVercode_hms())
                    .build());
        }
    }

    /**
     * 手动设置 App 实体
     *
     * @param req        FanWeiReq
     * @param bidRequest BidRequest
     */
    private static void setApp(FanWeiReq req, BidRequest bidRequest) {
        if (ObjectUtil.isNotEmpty(req.getApp())) {
            bidRequest.setApp(App.builder()
                    .name(req.getApp().getName())
                    .bundle(req.getApp().getPackagex())
                    .ver(req.getApp().getVersion())
                    .build());
        }
    }

    /**
     * 手动设置 Imp实体
     *
     * @param req        FanWeiReq
     * @param bidRequest BidRequest
     * @param mapSlotId  Map<String, Integer>
     */
    private static void setImp(FanWeiReq req, BidRequest bidRequest, Map<String, Integer> mapSlotId) {
        FanWeiImpReq rtbImp = req.getImp();
        Integer tagId = mapSlotId.get(rtbImp.getSlot_id());
        if (ObjectUtil.isEmpty(tagId)) {
            return;
        }
        Imp imp = Imp.builder()
                .tagid(tagId)
                .id(getBidId())
                .bidfloor(ObjectUtil.isNotEmpty(rtbImp.getBid_floor()) ? rtbImp.getBid_floor().intValue() : null)
                .build();
        if (CollectionUtil.isNotEmpty(rtbImp.getDeal())) {
            FanWeiDealReq dealReq = rtbImp.getDeal().get(0);
            Deal deal = new Deal();
            deal.setBidfloor(dealReq.getDeal_floor());
            bidRequest.setDealid(dealReq.getDeal_id());
        }
        bidRequest.setImp(Collections.singletonList(imp));
    }


    public static List<FanWeiBidRes> getBidRes(BidRequest bidRequest, BidResponse bidResponse, FanWeiReq req, FanWeiRes res) {
        Creative creative = bidResponse.getCreative();
        FanWeiBidRes bidRes = FanWeiBidRes.builder()
                .ad_id(bidRequest.getImp().get(0).getId())
                .price(bidResponse.getRealBidPrice())
                .deal(bidRequest.getDealid())
                .width(CollectionUtil.isNotEmpty(req.getImp().getMr_size()) ? Integer.valueOf(req.getImp().getMr_size().get(0).split("[*]")[0]) : null)
                .height(CollectionUtil.isNotEmpty(req.getImp().getMr_size()) ? Integer.valueOf(req.getImp().getMr_size().get(0).split("[*]")[1]) : null)
                .win_notice(bidResponse.getNurl())
                .landing(creative.getClickUrl())
                .dp_url(creative.getDeeplink())
                .build();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, FanWeiMacroEnum.mappingResult());
            // @formatter:off
            switch (item.getEvent()) {
                case IMP:
                    bidRes.setImp_tracking(callback);
                    break;
                case CLICK:
                    bidRes.setClick_tracking(callback);
                    break;
                case DP_SUCC:
                    bidRes.setDp_tracking(callback);
                    break;
            }
        });
        if (bidResponse.getSlot().getSlotTypeId().equals(4)) {
            bidRes.setMr_type(3);
            List<FanWeiAssetRes> assetRes = new ArrayList<>();
            if (StringUtils.hasText(creative.getTitle())) {
                assetRes.add(FanWeiAssetRes.builder()
                        .type(3)
                        .title(creative.getTitle())
                        .build());
            }
            if (StringUtils.hasText(creative.getTextDesc())) {
                assetRes.add(FanWeiAssetRes.builder()
                        .type(4)
                        .desc(creative.getTitle())
                        .build());
            }
            if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
                creative.getImgUrl().forEach(url -> {
                    assetRes.add(FanWeiAssetRes.builder()
                            .type(2)
                            .image(FanWeiImageRes.builder()
                                    .url(url)
                                    .w(CollectionUtil.isNotEmpty(req.getImp().getMr_size()) ? Integer.valueOf(req.getImp().getMr_size().get(0).split("[*]")[0]) : null)
                                    .h(CollectionUtil.isNotEmpty(req.getImp().getMr_size()) ? Integer.valueOf(req.getImp().getMr_size().get(0).split("[*]")[1]) : null)
                                    .build())
                            .build());
                });
            }
            if (StringUtils.hasText(creative.getVideoUrl())) {
                assetRes.add(FanWeiAssetRes.builder()
                        .type(1)
                        .video(FanWeiVideoRes.builder()
                                .url(creative.getVideoUrl())
                                .duration(creative.getDuration())
                                .h(CollectionUtil.isNotEmpty(req.getImp().getMr_size()) ? Integer.valueOf(req.getImp().getMr_size().get(0).split("[*]")[0]) : null)
                                .w(CollectionUtil.isNotEmpty(req.getImp().getMr_size()) ? Integer.valueOf(req.getImp().getMr_size().get(0).split("[*]")[1]) : null)
                                .build())
                        .build());
            }
            if (ObjectUtil.isNotEmpty(req.getImp().getNativex()) && CollectionUtil.isNotEmpty(req.getImp().getNativex().getTemplates())) {
                bidRes.setNativex(FanWeiNativeRes.builder().template_id(req.getImp().getNativex().getTemplates().get(0).getId()).assets(assetRes).build());
            } else {
                bidRes.setNativex(FanWeiNativeRes.builder().assets(assetRes).build());
            }
        } else if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            bidRes.setMr_type(1);
            bidRes.setMr_src(creative.getImgUrl().get(0));
        } else if (StringUtils.hasText(creative.getVideoUrl())) {
            bidRes.setMr_type(2);
            bidRes.setMr_src(creative.getVideoUrl());
            bidRes.setDuration(creative.getDuration());
        }
        if (StringUtils.hasText(creative.getClickUrl())) {
            bidRes.setAction(0);
        }
        if (StringUtils.hasText(creative.getAppPkg())) {
            bidRes.setAction(1);
            bidRes.setApp_desc(FanWeiAppDescRes.builder()
                    .name(creative.getAppName())
                    .packagex(creative.getAppPkg())
                    .wx_program_id(creative.getMini_program_id())
                    .wx_target_path(creative.getMini_program_path())
                    .build());
        }
        if (StringUtils.hasText(creative.getDeeplink())) {
            bidRes.setAction(2);
        }
        if (StringUtils.hasText(creative.getMini_program_path())) {
            bidRes.setAction(3);
        }
        return Collections.singletonList(bidRes);
    }

    public static Integer getWinPrice(String ap) throws SignatureException {
        Long Price = clickCrypto.decodePriceMicros(ap);
        return Price.intValue();
    }

    public static void main(String[] args) throws SignatureException {
        System.out.println(clickCrypto.decodePriceMicros("9FQIZAAAAAAtMTIwLWdxcP5FKUofEJxQF0ALvA") * 100);
    }
}
