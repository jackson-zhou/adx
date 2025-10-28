package com.dezhong.adx.rtb.controller.alliance;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.alliance.req.AllianceBidReq;
import com.dezhong.adx.rtb.controller.alliance.res.bean.AllianceBidResBean;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author by cjf on 2021/04/04.
 */
public class AllianceBidAdapter extends BaseBidAdapter {
    public static BidRequest getBidRequest(AllianceBidReq req) {
        // TODO 待优化，CPU消耗高
        return JSON.parseObject(JSON.toJSONBytes(req), BidRequest.class);
    }


    public static void getCreative(AllianceBidResBean allianceBidResBean, AllianceBidReq req, BidRequest bidRequest, BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();
        if (!bidResponse.isDividedInto() || bidResponse.isFixedPrice()) {
            allianceBidResBean.setPrice(bidResponse.getRealBidPrice());
        } else {
            bidResponse.setRealBidPrice(0);
        }
        allianceBidResBean.setOppoChannel(creative.getOppoChannel());
        allianceBidResBean.setDealid(bidResponse.getDealid());
        allianceBidResBean.setLogo(getLogo(creative));
        allianceBidResBean.setTitle(creative.getTitle());
        allianceBidResBean.setDesc(creative.getTextDesc());
        allianceBidResBean.setImages(getImage(creative));
        allianceBidResBean.setVideo(getVideo(creative));
        allianceBidResBean.setApp(getApp(creative));
        allianceBidResBean.setNurl(getTrackerUrlEncode(bidRequest, bidResponse, new Track(EventTypeEnum.WIN, null)).get(0));
        allianceBidResBean.setTracking(getTracking(bidRequest, bidResponse));
        allianceBidResBean.setTracking_header(getTrackingHeader(bidRequest, bidResponse));
        allianceBidResBean.setClickurl(creative.getClickUrl());
        allianceBidResBean.setClickurl_header(creative.getClickurlHeader());
        allianceBidResBean.setMacro(bidResponse.getClickposition());
        allianceBidResBean.setMini_program_id(creative.getMini_program_id());
        allianceBidResBean.setMini_program_path(creative.getMini_program_path());
        allianceBidResBean.setAd_type(getAdType(creative));
        if (StringUtils.hasText(creative.getDeeplink())) {
            allianceBidResBean.setIsdeep(1);
            allianceBidResBean.setDeeplink(creative.getDeeplink());
        } else {
            allianceBidResBean.setIsdeep(0);
        }
        if (ObjectUtil.isNotEmpty(allianceBidResBean.getApp())) {
            allianceBidResBean.setIsdown(1);
        } else {
            allianceBidResBean.setIsdown(0);
        }
        if (StringUtils.hasText(creative.getMini_program_path()) || StringUtils.hasText(creative.getMini_program_id())) {
            allianceBidResBean.setIsmin(1);
        } else {
            allianceBidResBean.setIsmin(0);
        }
        if (CollectionUtil.isNotEmpty(allianceBidResBean.getTracking_header())) {
            allianceBidResBean.setIs_tracking_header(1);
        } else {
            allianceBidResBean.setIs_tracking_header(0);
        }
    }

    private static List<AllianceBidResBean.Track> getTracking(BidRequest bidRequest, BidResponse bidResponse) {
        if (CollectionUtil.isNotEmpty(bidResponse.getTracking())) {
            List<AllianceBidResBean.Track> tracks = new ArrayList<>();
            bidResponse.getTracking().forEach(item -> {
                // 判断dp事件，如果dp链接是空的，就不返回给媒体
                if ((EventTypeEnum.DP_SUCC.equals(item.getEvent()) || EventTypeEnum.DP_FAIL.equals(item.getEvent())) &&
                        !StringUtils.hasText(bidResponse.getCreative().getDeeplink())) {
                    return;
                }
                AllianceBidResBean.Track track = new AllianceBidResBean.Track();
                track.setEvent(item.getEvent().getKey());
                track.setUrls(getTrackerUrlEncode(bidRequest, bidResponse, item));
                tracks.add(track);
            });
            return tracks;
        }
        return null;
    }

    public static List<TrackingHeader> getTrackingHeader(BidRequest bidRequest, BidResponse bidResponse) {
        if (CollectionUtil.isNotEmpty(bidResponse.getTrackingHeader())) {
            List<TrackingHeader> tracks = new ArrayList<>();
            bidResponse.getTrackingHeader().forEach(item -> {
                // 判断dp事件，如果dp链接是空的，就不返回给媒体
                if ((EventTypeEnum.DP_SUCC.equals(item.getEvent()) || EventTypeEnum.DP_FAIL.equals(item.getEvent())) &&
                        !StringUtils.hasText(bidResponse.getCreative().getDeeplink())) {
                    return;
                }
                TrackingHeader track = new TrackingHeader();
                track.setEvent(item.getEvent());
                track.setHeader_urls(getTrackerHeaderUrlEncode(bidRequest, bidResponse, item));
                tracks.add(track);
            });
            return tracks;
        }
        return null;
    }

    private static AllianceBidResBean.App getApp(Creative creative) {
        if (ObjectUtils.isEmpty(creative.getAppPkg())) {
            return null;
        }
        return AllianceBidResBean.App.builder()
                .bundle(creative.getAppPkg())
                .build();
    }

    private static List<AllianceBidResBean.Image> getImage(Creative creative) {
        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            List<AllianceBidResBean.Image> imageList = new ArrayList<>();
            List<String> imageUrls = creative.getImgUrl();
            for (String imageUrl : imageUrls) {
                imageList.add(AllianceBidResBean.Image.builder()
                        .url(imageUrl)
                        .w(creative.getWidth())
                        .h(creative.getHeight())
                        .build());
            }
            return imageList;
        }
        return null;
    }

    private static AllianceBidResBean.Video getVideo(Creative creative) {
        if (ObjectUtils.isEmpty(creative.getVideoUrl())) {
            return null;
        }
        return AllianceBidResBean.Video.builder()
                .duration(creative.getDuration())
                .w(creative.getVideoWidth())
                .h(creative.getVideoHeight())
                .url(creative.getVideoUrl()).build();
    }

    private static AllianceBidResBean.Logo getLogo(Creative creative) {
        if (StringUtils.hasText(creative.getLogoUrl())) {
            return AllianceBidResBean.Logo.builder()
                    .url(creative.getLogoUrl())
                    .source(creative.getLogoSource())
                    .build();
        }
        return null;
    }

    private static Integer getAdType(Creative creative) {
        //1=纯文本类型，2=纯图片类型，3=图文类型，4=视频类型
        if (StringUtils.hasText(creative.getVideoUrl())) {
            return 4;
        } else if (CollectionUtil.isNotEmpty(creative.getImgUrl()) &&
                (StringUtils.hasText(creative.getTitle()) || StringUtils.hasText(creative.getTextDesc()))) {
            return 3;
        } else if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            return 2;
        } else {
            return 1;
        }
    }

}
