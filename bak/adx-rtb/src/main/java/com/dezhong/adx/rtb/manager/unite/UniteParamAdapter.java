package com.dezhong.adx.rtb.manager.unite;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.unite.req.UniteBidReq;
import com.dezhong.adx.rtb.manager.unite.req.bean.UniteImpReqBean;
import com.dezhong.adx.rtb.manager.unite.res.bean.UniteBidResBean;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class UniteParamAdapter extends BasicParamAdapter<UniteBidReq, UniteBidResBean> {

    @Override
    public UniteBidReq getRequest(BidRequest bidRequest, Slot slot) {
        UniteBidReq requestDTO = JSON.parseObject(JSON.toJSONString(bidRequest), UniteBidReq.class);
        for (UniteImpReqBean imp : requestDTO.getImp()) {
            requestDTO.setBidfloor(imp.getBidfloor());
            requestDTO.setRofit(imp.getRofit());
            requestDTO.getApp().setId(slot.getDspSlotExt());
            imp.setTagid(slot.getDspSlotCode());
            imp.setBidfloor(imp.getBidfloor() + imp.getRofit());
            imp.setPmp(null);
            requestDTO.setImpid(imp.getId());
            return requestDTO;
        }
        return null;
    }


    @Override
    public BidResponse getResponse(UniteBidReq request, UniteBidResBean ad, BidRequest bidRequest, Slot slot) {

        List<Track> tracking = JSON.parseArray(JSON.toJSONString(ad.getTracking()), Track.class);
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(request.getImpid())
                .tagid(slot.getSlotId())
                .rofit(request.getRofit())
                .bidPrice(request.getBidfloor())
                .basePrice(ad.getPrice())
                .nurl(CollectionUtil.isNotEmpty(ad.getNurl()) ? ad.getNurl().get(0) : null)
                .slot(slot)
                .build();

        if (request.getImp().get(0).getExt() != null && StringUtils.hasText(request.getImp().get(0).getExt().getQueryWord())
                && ad.getApp() != null && StringUtils.hasText(ad.getApp().getBundle())) {
            bidResponse.setExt(BidResponseExt.builder()
                    .queryWord(request.getImp().get(0).getExt().getQueryWord())
                    .appBundle(ad.getApp().getBundle())
                    .dspId(slot.getDspId())
                    .build());
        }

        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getClickurl())
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .oppoChannel(ad.getOppoChannel())
                .build();
        if (ad.getLogo() != null) {
            creative.setLogoSource(ad.getLogo().getSource());
            creative.setLogoUrl(ad.getLogo().getUrl());
        }
        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            ad.getImages().forEach(image -> imgs.add(image.getUrl()));
        }
        // 判断是否是下载类
        if (ad.getApp() != null) {
            creative.setAppPkg(ad.getApp().getBundle());
            creative.setAppName(ad.getApp().getName());
        }
        // 设置视频回调
        if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            creative.setDuration(ad.getVideo().getDuration());
            creative.setVideoUrl(ad.getVideo().getUrl());
        }
        tracking.removeIf(Objects::isNull);
        tracking = tracking.stream().filter(item -> CollectionUtil.isNotEmpty(item.getUrls())).collect(Collectors.toList());
        creative.setImgUrl(imgs);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
