package com.dezhong.adx.rtb.manager.yidianzixun;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yidianzixun.protobuf.YizxRtb;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by cjf on 2021/09/22.
 */
@Component
public class YiDianZiXunParamAdapter extends BasicParamAdapter<BasicBidRequest, YizxRtb.SeatBid> {
    @Override
    public BasicBidRequest getRequest(BidRequest bidRequest, Slot slot) {
        Device device = bidRequest.getDevice();
        String didId = StringUtils.hasText(device.getDid()) ? device.getDid() : device.getIdfa();
        String didMd5 = StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() : device.getIdfamd5();

        BasicBidRequest yizxReq = new BasicBidRequest();
        YizxRtb.BidRequest.Builder req = YizxRtb.BidRequest.newBuilder();
        req.setId(bidRequest.getId());
        req.setApp(YizxRtb.App.newBuilder()
                .setName(bidRequest.getApp().getName())
                .setBundle(bidRequest.getApp().getBundle())
                .setVer(bidRequest.getApp().getVer())
                .build());
        req.setDevice(YizxRtb.Device.newBuilder()
                .setGeo(YizxRtb.Geo.newBuilder()
                        .setLat(device.getGeo().getLat() != null ? device.getGeo().getLat().floatValue() : 0F)
                        .setLon(device.getGeo().getLon() != null ? device.getGeo().getLon().floatValue() : 0F)
                        .build())
                .setUa(device.getUa())
                .setIp(device.getIp())
                .setDevicetypeValue(YdzxMatchObject.matchDeviceType(device.getDevicetype()))
                .setOs(device.getOs().getIndex())
                .setOsv(device.getOsv())
                .setW(device.getW())
                .setH(device.getH())
                .setMake(device.getMake())
                .setModel(device.getModel())
                .setPpi(device.getPpi() != null ? device.getPpi() : 0)
                .setConnectiontypeValue(YdzxMatchObject.matchConnectionType(device.getConnectiontype()))
                .setOperatortypeValue(YdzxMatchObject.matchOperatortype(device.getCarrier()))
                .setDid(StringUtils.hasText(didId) ? didId : "")
                .setDidmd5(StringUtils.hasText(didMd5) ? didMd5 : "")
                .setOaid(!StringUtils.hasText(device.getOaid()) ? "" : device.getOaid())
                .setOaidmd5(!StringUtils.hasText(device.getOaidmd5()) ? "" : device.getOaidmd5())
                .setMac(StringUtils.hasText(device.getMac()) ? device.getMac() : "")
                .setMacmd5(StringUtils.hasText(device.getMacmd5()) ? device.getMacmd5() : "")
                .setDpid(StringUtils.hasText(device.getDpid()) ? device.getDpid() : "")
                .setDpidmd5(StringUtils.hasText(device.getDpidmd5()) ? device.getDpidmd5() : "")
                .build());

        for (Imp imp : bidRequest.getImp()) {
            YizxRtb.Imp.Builder impBuilder = YizxRtb.Imp.newBuilder()
                    .setSlotId(slot.getDspSlotCode());
            if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
                impBuilder.setBidfloor(imp.getBidfloor() + imp.getRofit());
            }
            req.addImp(impBuilder.build());
            if (imp.getDplink() != null && imp.getDplink() == 1) {
                req.setExt(YizxRtb.Ext.newBuilder().setDeeplinkSupported(true).build());
            } else {
                req.setExt(YizxRtb.Ext.newBuilder().setDeeplinkSupported(false).build());
            }
            yizxReq.setPdFormat(req);
            yizxReq.setRofit(imp.getRofit());
            yizxReq.setBidfloor(imp.getBidfloor());
            yizxReq.setImpid(imp.getId());
            return yizxReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(BasicBidRequest req, YizxRtb.SeatBid res, BidRequest bidRequest, Slot slot) {
        YizxRtb.SeatBid seatBid = (YizxRtb.SeatBid) res;
        BasicBidRequest yizxReq = (BasicBidRequest) req;

        List<Track> tracking = new ArrayList<>();
        YizxRtb.Bid bid = seatBid.getBid(0);
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(bid.getId())
                .rofit(yizxReq.getRofit())
                .bidPrice(yizxReq.getBidfloor())
                .impid(yizxReq.getImpid())
                .tagid(slot.getSlotId())
                .adid(bid.getAdid())
                .crid(bid.getCrid())
                .slot(slot)
                .build();
        if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
            bidResponse.setBasePrice(bid.getPrice());
        } else {
            bidResponse.setBasePrice(0);
        }
        Creative creative = Creative.builder()
                .deeplink(bid.getDeeplinkurl())
                .title(bid.getTitle())
                .build();
        if (StringUtils.hasText(bid.getCurl())) {
            creative.setClickUrl(bid.getCurl());
        } else if (StringUtils.hasText(bid.getDurl())) {
            creative.setClickUrl(bid.getDurl());
        }

        bidResponse.setNurl(bid.getNurl());
        tracking.add(macroSubstitution(EventTypeEnum.IMP, bid.getMurlList()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, bid.getCmurlList()));
        if (StringUtils.hasText(bid.getDeeplinkurl())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_START, null));
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, bid.getDeeplinkmurlList()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, null));
        }

        // 判断是否是下载类
        if (StringUtils.hasText(bid.getDurl())) {
            creative.setAppPkg(bid.getDpkgname());
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, bid.getDmurlList()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, bid.getDownsuccessurlList()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, null));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, null));
        }

        // 设置视频回调
        if (ObjectUtils.isNotEmpty(bid.getVideo()) && StringUtils.hasText(bid.getVideo().getVideourl())) {
            creative.setVideoUrl(bid.getVideo().getVideourl());
            creative.setVideoWidth(bid.getVideo().getW());
            creative.setVideoHeight(bid.getVideo().getH());
            creative.setDuration((int) bid.getVideo().getVideoduration());
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, bid.getPlayvideomurlList()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, bid.getFinishvideomurlList()));
        }

        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(bid.getAurlList())) {
            imgs.addAll(bid.getAurlList());
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
