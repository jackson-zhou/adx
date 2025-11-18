package com.dezhong.adx.rtb.manager.pdd;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.pdd.enums.PddCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.pdd.enums.PddConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.pdd.enums.PddDeviceTypeEnum;
import com.dezhong.adx.rtb.manager.pdd.enums.PddOsTypeEnum;
import com.dezhong.adx.rtb.manager.pdd.req.PddReq;
import com.dezhong.adx.rtb.manager.pdd.req.bean.*;
import com.dezhong.adx.rtb.manager.pdd.res.PddRes;
import com.dezhong.adx.rtb.manager.pdd.res.bean.PddAdmRes;
import com.dezhong.adx.rtb.manager.pdd.res.bean.PddBidRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.util.*;

@Component
public class PddParamAdapter extends BasicParamAdapter<PddReq, PddRes> {
    @Override
    public PddReq getRequest(BidRequest bidRequest, Slot slot) {
        PddConfig pddConfig = JSON.parseObject(slot.getDspSlotExt(), PddConfig.class);
        List<PddTemplateReq> pddTemplateReqs = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(pddConfig.getTemplate_ids())) {
            pddConfig.getTemplate_ids().forEach(ids -> {
                pddTemplateReqs.add(PddTemplateReq.builder().template_id(ids).build());
            });
        }
        if (StringUtils.hasText(pddConfig.getAdx_secret())) {
            slot.setEkey(pddConfig.getAdx_secret());
        }
        PddReq pddReq = PddReq.builder()
                .adx_id(pddConfig.getAdxId())
                .request_id(getBidId())
                .at(1)
                .app(setApp(bidRequest.getApp()))
                .device(setDevice(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            pddReq.setImp(Collections.singletonList(setImp(imp, slot, pddTemplateReqs)));
            pddReq.setBidfloor(imp.getBidfloor());
            pddReq.setRofit(imp.getRofit());
            pddReq.setImpid(imp.getId());
            pddReq.setTagid(imp.getTagid());
            return pddReq;
        }
        return null;
    }

    /**
     * 手动设置 device实体
     *
     * @param device Device
     * @return PddDeviceReq
     */
    private PddDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            String imeiMd5 = StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() :
                    StringUtils.hasText(device.getDid()) ? DigestUtils.md5DigestAsHex(device.getDid().getBytes()) : "";
            String oaidMd5 = StringUtils.hasText(device.getOaidmd5()) ? device.getOaidmd5() :
                    StringUtils.hasText(device.getOaid()) ? DigestUtils.md5DigestAsHex(device.getOaid().getBytes()) : "";
            String idfaMd5 = StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() :
                    StringUtils.hasText(device.getIdfa()) ? DigestUtils.md5DigestAsHex(device.getIdfa().getBytes()) : "";
            String androidMd5 = StringUtils.hasText(device.getDpidmd5()) ? device.getDpidmd5() :
                    StringUtils.hasText(device.getDpid()) ? DigestUtils.md5DigestAsHex(device.getDpid().getBytes()) : "";
            return PddDeviceReq.builder()
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .devicetype(PddDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .os(PddOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .h(device.getH())
                    .w(device.getW())
                    .connectiontype(PddConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .carrier(PddCarrierTypeReqEnum.match(device.getCarrier()))
                    .imei(device.getDid())
                    .imei_md5(imeiMd5)
                    .androidid(device.getDpid())
                    .androidid_md5(androidMd5)
                    .idfa(device.getIdfa())
                    .idfa_md5(idfaMd5)
                    .oaid(device.getOaid())
                    .oaid_md5(oaidMd5)
                    .caid(device.getCaid())
                    .boot_time(device.getBootmark())
                    .update_time(device.getUpdatemark())
                    .geo(PddGeoReq.builder()
                            .longitude(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .latitude(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app App
     * @return PddAppReq
     */
    private PddAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return PddAppReq.builder()
                    .id(app.getId())
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .version(app.getVer())
                    .app_scheme(app.getStoreurl())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp 实体
     *
     * @param imp          Imp
     * @param slot         Slot
     * @param templateReqs List<PddTemplateReq>
     * @return PddImpReq
     */
    private PddImpReq setImp(Imp imp, Slot slot, List<PddTemplateReq> templateReqs) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            return PddImpReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .bidfloor(imp.getBidfloor() + imp.getRofit())
                    .templates(templateReqs)
                    .content_type(Arrays.asList(1, 2))
                    .support_deeplink(true)
                    .h(imp.getH())
                    .w(imp.getW())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(PddReq req, PddRes res, BidRequest bidRequest, Slot slot) {
        PddBidRes bidRes = res.getSeatbid().get(0).getBid().get(0);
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
                .basePrice(bidRes.getPrice())
                .nurl(bidRes.getNurl())
                .build();

        Creative creative = Creative.builder()
                .clickUrl(bidRes.getClick_url())
                .deeplink(bidRes.getDeeplink_url())
                .appName(bidRes.getApp_name())
                .appPkg(bidRes.getApp_bundle())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, bidRes.getIurl(), null));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, bidRes.getCurl(), null));

        PddAdmRes ad = bidRes.getAdm();
        if (ObjectUtil.isNotEmpty(ad)) {
            creative.setTitle(ad.getTitle());
            creative.setTextDesc(ad.getDesc());
            if (CollectionUtil.isNotEmpty(ad.getImage_url())) {
                imgs.addAll(ad.getImage_url());
                creative.setWidth(ad.getWidth());
                creative.setHeight(ad.getHeight());
            } else if (ObjectUtil.isNotEmpty(ad.getVideo_url())) {
                creative.setVideoUrl(ad.getVideo_url());
                creative.setDuration(ad.getDuration());
                creative.setVideoWidth(ad.getWidth());
                creative.setVideoHeight(ad.getHeight());
            }
        }

        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
