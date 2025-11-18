package com.dezhong.adx.rtb.manager.duomeng;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.duomeng.enums.*;
import com.dezhong.adx.rtb.manager.duomeng.protobuf.DuoMengRtb;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by szl on 2023/2/7 15:28.
 */
@Component
public class DuoMengParamAdapter extends BasicParamAdapter<BasicBidRequest, DuoMengRtb.RTBAdsResponse> {
    public DuoMengParamAdapter() {
        mappingResult = DuoMengMacroTypeEnum.mappingResult();
    }

    @Override
    public BasicBidRequest getRequest(BidRequest bidRequest, Slot slot) {
        BasicBidRequest duoMengReq = new BasicBidRequest();
        DuoMengRtb.RTBAdsRequest.Builder req = DuoMengRtb.RTBAdsRequest.newBuilder();
        String strId = Upset(System.currentTimeMillis() + getRandomNickname(5));
        req.setReqId(Long.parseLong(strId));
        req.setDevice(setDevice(bidRequest.getDevice()));
        req.setApp(setApp(bidRequest.getApp(), bidRequest.getDevice()));
        req.setIsDeeplink(true);
        for (Imp imp : bidRequest.getImp()) {
            req.addImp(setImp(imp, slot, strId));
            req.setReqTms(System.currentTimeMillis());

            duoMengReq.setPdFormat(req);
            duoMengReq.setRofit(imp.getRofit());
            duoMengReq.setBidfloor(imp.getBidfloor());
            duoMengReq.setImpid(imp.getId());
            return duoMengReq;
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return DuoMengRtb.RTBAdsRequest.Impression
     */
    private DuoMengRtb.RTBAdsRequest.Impression setImp(Imp imp, Slot slot, String strId) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            String[] templateIds = slot.getDspSlotExt().split("[,，]");
            List<Long> templateIdList = new ArrayList<>();
            for (String templateId : templateIds) {
                if (StringUtils.hasText(templateId)) {
                    templateIdList.add(Long.parseLong(templateId));
                }
            }

            DuoMengRtb.RTBAdsRequest.Impression.Builder impRe = DuoMengRtb.RTBAdsRequest.Impression.newBuilder()
                    .setId(Integer.parseInt(strId.substring(0, 9)))
                    .addAllTemplateId(templateIdList)
                    .setAdslotId(slot.getDspSlotCode());
            if (imp.getBidfloor() > 0 && imp.getRofit() > 0) {
                impRe.setBidFloor(imp.getBidfloor() + imp.getRofit());
            }
            return impRe.build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app    App
     * @param device Device
     * @return DuoMengRtb.RTBAdsRequest.App
     */
    private DuoMengRtb.RTBAdsRequest.App setApp(App app, Device device) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(device)) {
            return DuoMengRtb.RTBAdsRequest.App.newBuilder()
                    .setAppName(StringUtils.hasText(app.getName()) ? app.getName() : "")
                    .setPackageName(StringUtils.hasText(app.getBundle()) ? app.getBundle() : "")
                    .setAppVersion(StringUtils.hasText(app.getVer()) ? app.getVer() : "")
                    .setAppStoreVersion(StringUtils.hasText(device.getAppstore_ver()) ? device.getAppstore_ver() : "")
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     *
     * @param device Device
     * @return DuoMengRtb.RTBAdsRequest.Device
     */
    private DuoMengRtb.RTBAdsRequest.Device setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return DuoMengRtb.RTBAdsRequest.Device.newBuilder()
                    .setIp(StringUtils.hasText(device.getIp()) ? device.getIp() : "")
                    .setUserAgent(StringUtils.hasText(device.getUa()) ? device.getUa() : "")
                    .setIdfa(StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : "")
                    .setIdfaMd5(StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() : "")
                    .setImei(StringUtils.hasText(device.getDid()) ? device.getDid() : "")
                    .setImeiMd5(StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() : "")
                    .setOaid(StringUtils.hasText(device.getOaid()) ? device.getOaid() : "")
                    .setOaidMd5(StringUtils.hasText(device.getOaidmd5()) ? device.getOaidmd5() : "")
                    .setAndroidId(StringUtils.hasText(device.getDpid()) ? device.getDpid() : "")
                    .setDeviceType(DuoMengDeviceTypeEnum.match(device.getDevicetype()))
                    .setBrand(StringUtils.hasText(device.getMake()) ? device.getMake() : "")
                    .setModel(StringUtils.hasText(device.getModel()) ? device.getModel() : "")
                    .setOs(DuoMengOsTypeEnum.match(device.getOs()))
                    .setOsv(StringUtils.hasText(device.getOsv()) ? device.getOsv() : "")
                    .setNetwork(DuoMengConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .setOperator(DuoMengCarrierTypeReqEnum.match(device.getCarrier()))
                    .setWidth(ObjectUtil.isNotEmpty(device.getW()) ? device.getW() : 0)
                    .setHeight(ObjectUtil.isNotEmpty(device.getH()) ? device.getH() : 0)
                    .setOrientation(DuoMengOrientationEnum.match(device.getOrientation()))
                    .setGeo(
                            DuoMengRtb.RTBAdsRequest.Device.Geo.newBuilder()
                                    .setLat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat() : 0.00 : 0.00)
                                    .setLon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon() : 0.00 : 0.00)
                                    .build()
                    )
                    .setMac(StringUtils.hasText(device.getMac()) ? device.getMac() : "0:0:0:0:0")
                    .setBootMark(StringUtils.hasText(device.getBootmark()) ? device.getBootmark() : "")
                    .setUpdateMark(StringUtils.hasText(device.getUpdatemark()) ? device.getUpdatemark() : "")
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(BasicBidRequest req, DuoMengRtb.RTBAdsResponse res, BidRequest bidRequest, Slot slot) {
        DuoMengRtb.RTBAdsResponseInfo.Seat.Ad ad = res.getInfo(0).getSeat(0).getAd(0);

        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .basePrice(ObjectUtil.isNotEmpty(ad.getBidPrice()) ? Integer.parseInt(String.valueOf(ad.getBidPrice())) : 0)
                .nurls(ad.getWinNoticeUrlList())
                .build();
        Creative creative = Creative.builder()
                .title(ad.getMaterial().getTitle())
                .textDesc(ad.getMaterial().getDescription())
                .width(ad.getMaterial().getWidth())
                .height(ad.getMaterial().getHeight())
                .appName(ad.getAppName())
                .appPkg(ad.getPackageName())
                .clickUrl(StringUtils.hasText(ad.getClickThroughUrl()) ? ad.getClickThroughUrl() : StringUtils.hasText(ad.getLandingUrl()) ? ad.getLandingUrl() : StringUtils.hasText(ad.getDownloadUrl()) ? ad.getDownloadUrl() : null)
                .mini_program_id(ad.getMiniAppName())
                .mini_program_path(ad.getMiniAppPath())
                .deeplink(StringUtils.hasText(ad.getDeeplinkUrl()) ? ad.getDeeplinkUrl() : StringUtils.hasText(ad.getUniversalLink()) ? ad.getUniversalLink() : null)
                .build();

        Map<String, List<String>> eventTrack = new HashMap<>(ad.getEventTrackList().size());
        if (CollectionUtil.isNotEmpty(ad.getEventTrackList())) {
            for (DuoMengRtb.RTBAdsResponseInfo.Seat.Ad.EventTrack duoMengEventTrackRes : ad.getEventTrackList()) {
                eventTrack.put(DuoMengEventNameEnum.match(duoMengEventTrackRes.getType()), duoMengEventTrackRes.getUrlList());
            }
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImpressionTrackingUrlList(), DuoMengMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClickTrackingUrlList(), DuoMengMacroTypeEnum.mappingResult()));

        //判断是否调起
        if (StringUtils.hasText(ad.getDeeplinkUrl())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, macroDpSucc(ad.getDpTrackingUrlList()), DuoMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, macroDpFail(ad.getDpTrackingUrlList()), DuoMengMacroTypeEnum.mappingResult()));
        }

        if (ObjectUtil.isNotEmpty(ad.getMaterial())) {
            //判断是否图片集
            if (CollectionUtil.isNotEmpty(ad.getMaterial().getImgUrlsList())) {
                for (String imgUrl : ad.getMaterial().getImgUrlsList()) {
                    if (StringUtils.hasText(imgUrl)) {
                        imgs.add(imgUrl);
                    }
                }
            }

            //判断视频
            if (StringUtils.hasText(ad.getMaterial().getVideoUrl())) {
                creative.setVideoUrl(ad.getMaterial().getVideoUrl());
                if (StringUtils.hasText(ad.getMaterial().getVideoCover())) {
                    imgs.add(ad.getMaterial().getVideoCover());
                }
                creative.setDuration(ad.getMaterial().getVideoDuration());
                
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, eventTrack.get("VIDEO_START"), DuoMengMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, eventTrack.get("VIDEO_END"), DuoMengMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, eventTrack.get("DOWN_START"), DuoMengMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, eventTrack.get("DOWN_END"), DuoMengMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, eventTrack.get("INSTALL_END"), DuoMengMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, eventTrack.get("VIDEO_HALF"), DuoMengMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private List<String> macroDpSucc(List<String> urls) {
        List<String> newUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)) {
            urls.forEach(url -> {
                newUrls.add(url.replace("{DP_RESULT}", String.valueOf(0)));
            });
            return newUrls;
        }
        return newUrls;
    }

    private List<String> macroDpFail(List<String> urls) {
        List<String> newUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)) {
            urls.forEach(url -> {
                newUrls.add(url.replace("{DP_RESULT}", String.valueOf(1)).replace("{DP_REASON}", String.valueOf(3)));
            });
            return newUrls;
        }
        return newUrls;
    }

    public static void main(String[] args) {
//        System.out.println((int) (Math.random() * 100) + 1);

//        System.out.println(System.currentTimeMillis() + getRandomNickname(10));
//        String reqId = System.currentTimeMillis() + getRandomNickname(10);
//        System.out.println(reqId);
//        System.out.println(Upset(reqId));
//        long aa = Long.parseLong("2672971252123312123");
//        String aa = System.currentTimeMillis() + getRandomNickname(6);
//        Long bb = Long.parseLong("4721842098353848556");
//        System.out.println(bb);
//        Integer aa = 472184202;
        String vv = "472184202";
        System.out.println(vv.substring(0, 8));
    }

    //字符串打乱的方法
    public static String Upset(String str) {
        char[] arr = str.toCharArray();
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {   //从0索引开始打乱数组
            int index = r.nextInt(arr.length);  //形成随机索引
            char temp = arr[i];                 //中间变量
            arr[i] = arr[index];                //随机索引的数组赋值给当前循环的数组
            arr[index] = temp;                  //值互换
        }
        str = new String(arr);                  //把数组转换成字符串
        return str;                            //返回字符串
    }

    public static String getRandomNickname(int length) {
        StringBuilder val = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            val.append(random.nextInt(10));
        }
        return val.toString();
    }

}
