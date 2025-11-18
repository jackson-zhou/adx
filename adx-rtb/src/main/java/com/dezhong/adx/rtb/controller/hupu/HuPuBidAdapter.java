package com.dezhong.adx.rtb.controller.hupu;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.hupu.enums.*;
import com.dezhong.adx.rtb.controller.hupu.req.HuPuBidReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuAppBeanReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuDeviceBeanReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuImpBeanReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuNativeBeanReq;
import com.dezhong.adx.rtb.controller.hupu.res.bean.*;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author by cjf on 2021/12/20.
 */
public class HuPuBidAdapter extends BaseBidAdapter {


    public static BidRequest getBidRequest(HuPuBidReq req) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(req.getId());
        setImp(req, bidRequest);
        setDevice(req, bidRequest);
        setApp(req, bidRequest);
        return bidRequest;
    }

    private static void setApp(HuPuBidReq req, BidRequest bidRequest) {
        HuPuAppBeanReq reqApp = req.getApp();
        App app = App.builder()
                .bundle(reqApp.getBundle())
                .ver(reqApp.getVersion())
                .name(reqApp.getName())
                .build();
        bidRequest.setApp(app);
    }

    private static void setDevice(HuPuBidReq req, BidRequest bidRequest) {
        HuPuDeviceBeanReq reqDevice = req.getDevice();
        Device device = Device.builder()
                .ua(reqDevice.getUa())
                .ip(reqDevice.getIp())
                .devicetype(HuPuDeviceTypeEnum.match(reqDevice.getDevicetype()))
                .make(reqDevice.getMake())
                .model(reqDevice.getModel())
                .os(HuPuOsEnum.match(reqDevice.getOs()))
                .osv(reqDevice.getOsv())
                .h(reqDevice.getScreenheight())
                .w(reqDevice.getScreenwidth())
                .carrier(HuPuCarrierEnum.match(reqDevice.getCarrier()))
                .connectiontype(HuPuConnectionTypeEnum.match(reqDevice.getConnectiontype()))
                .did(reqDevice.getImei())
                .oaid(reqDevice.getOaid())
                .idfa(reqDevice.getIdfa())
                .openudid(reqDevice.getOpenudid())
                .dpid(reqDevice.getAndroidid())
                .orientation(OrientationTypeEnum.VERTICAL)
                .build();
        bidRequest.setDevice(device);
    }

    private static void setImp(HuPuBidReq req, BidRequest bidRequest) {
        List<HuPuImpBeanReq> reqImp = req.getImp();
        Collections.shuffle(reqImp);
        for (HuPuImpBeanReq hupuImp : reqImp) {
            Imp imp = new Imp();
            imp.setId(req.getId());
            //imp.setTagid(ZqkdAdEnum.getTagid(hupuImp.getPid()));
            imp.setBidfloor(new BigDecimal(hupuImp.getBidfloor()).intValue());
            HuPuNativeBeanReq impNativex = hupuImp.getNativex();
            if (ObjectUtil.isNotEmpty(impNativex.getImage_url())) {
                Banner banner = new Banner();
                banner.setW(impNativex.getImage_url().getW());
                banner.setH(impNativex.getImage_url().getH());
                banner.setMimes(impNativex.getImage_url().getMimes());
                imp.setBanner(banner);
            }
            if (ObjectUtil.isNotEmpty(impNativex.getVideo_url())) {
                Video video = new Video();
                video.setH(impNativex.getVideo_url().getH());
                video.setW(impNativex.getVideo_url().getW());
                video.setMimes(impNativex.getVideo_url().getMimes());
                video.setMaxduration(impNativex.getVideo_url().getMaxduration());
                video.setMinduration(impNativex.getVideo_url().getMinduration());
            }
            bidRequest.setImp(Collections.singletonList(imp));
            return;
        }
    }


    public static HuPuBidBeanRes getBidRes(BidRequest bidRequest, BidResponse bidResponse) {
        HuPuBidBeanRes bidBeanRes = new HuPuBidBeanRes();
        bidBeanRes.setId(bidResponse.getId());
        bidBeanRes.setImpid(bidResponse.getImpid());
        bidBeanRes.setPrice(bidResponse.getRealBidPrice());
        bidBeanRes.setNativex(getNativeRes(bidResponse));
        bidBeanRes.setNurl(macroSubstitution(getTrackerUrlEncode(bidRequest, bidResponse, new Track(EventTypeEnum.WIN, null)), HuPuMacroEnum.mappingResult()).get(0));
        bidBeanRes.setCrid(bidResponse.getCrid() == null ? getCreativeMd5(bidResponse.getCreative()) : bidResponse.getCrid());
        bidBeanRes.setExt(getExtRes(bidRequest, bidResponse));
        return bidBeanRes;
    }

    private static HuPuBidExtBeanRes getExtRes(BidRequest bidRequest, BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();
        Map<EventTypeEnum, List<String>> trackMap = new HashMap<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, HuPuMacroEnum.mappingResult());
            trackMap.put(item.getEvent(), callback);
        });
        return HuPuBidExtBeanRes.builder()
                .pm(trackMap.get(EventTypeEnum.IMP))
                .cm(trackMap.get(EventTypeEnum.CLICK))
                .sm(trackMap.get(EventTypeEnum.VIDEO_START))
                .em(trackMap.get(EventTypeEnum.VIDEO_END))
                .vm(trackMap.get(EventTypeEnum.VIDEO_PAUSE))
                .lm(trackMap.get(EventTypeEnum.DP_SUCC))
                .pkd(getPkdRes(creative))
                .build();

    }

    private static HuPuPkdExtBeanRes getPkdRes(Creative creative) {
        if (!StringUtils.hasText(creative.getAppPkg())) {
            return null;
        }

        return HuPuPkdExtBeanRes.builder()
                .name(creative.getAppName())
                .icon(creative.getAppIconUrl())
                .package_name(creative.getAppPkg())
                .developer(creative.getAppPublisher())
                .version(creative.getAppVersionName())
                .permission_url(creative.getAppUserRights())
                .privacy_url(creative.getAppPrivacyAgreement())
                .build();
    }

    private static HuPuBidNativeBeanRes getNativeRes(BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();
        return HuPuBidNativeBeanRes.builder()
                .title(creative.getTitle())
                .image(getImageRes(creative))
                .video(getVideoRes(creative))
                .brand(StringUtils.hasText(creative.getLogoSource()) ? creative.getLogoSource() : "赞助商")
                .link(getLinkRes(creative))
                .build();
    }

    private static HuPuLinkBeanRes getLinkRes(Creative creative) {
        if (!StringUtils.hasText(creative.getAppPkg())) {
            return null;
        }

        return HuPuLinkBeanRes.builder()
                .ldp(creative.getClickUrl())
                .ldptype(2)
                .dp(creative.getDeeplink())
                .build();
    }

    private static HuPuVideoBeanRes getVideoRes(Creative creative) {
        if (!StringUtils.hasText(creative.getVideoUrl())) {
            return null;
        }
        return HuPuVideoBeanRes.builder()
                .duration(creative.getDuration())
                .size(creative.getVideoSize())
                .height(creative.getVideoHeight())
                .width(creative.getVideoWidth())
                .url(creative.getVideoUrl())
                .build();
    }

    private static HuPuImageBeanRes getImageRes(Creative creative) {
        if (CollectionUtil.isEmpty(creative.getImgUrl())) {
            return null;
        }
        return HuPuImageBeanRes.builder().url(creative.getImgUrl().get(0))
                .height(creative.getHeight())
                .width(creative.getWidth())
                .build();
    }
}
