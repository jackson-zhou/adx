package com.dezhong.adx.rtb.manager.tongcheng;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.tongcheng.enums.*;
import com.dezhong.adx.rtb.manager.tongcheng.req.TongChengReq;
import com.dezhong.adx.rtb.manager.tongcheng.req.bean.TongChengAppReq;
import com.dezhong.adx.rtb.manager.tongcheng.req.bean.TongChengDeviceReq;
import com.dezhong.adx.rtb.manager.tongcheng.req.bean.TongChengImpressionReq;
import com.dezhong.adx.rtb.manager.tongcheng.req.bean.TongChengJaidReq;
import com.dezhong.adx.rtb.manager.tongcheng.res.TongChengRes;
import com.dezhong.adx.rtb.manager.tongcheng.res.bean.TongChengDataRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.RSAEncryptUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/2/6 19:35.
 */
@Component
public class TongChengParamAdapter extends BasicParamAdapter<TongChengReq, TongChengRes> {
    public TongChengParamAdapter(){mappingResult = TongChengMacroTypeEnum.mappingResult();}

    @Override
    public TongChengReq getRequest(BidRequest bidRequest, Slot slot) {
        TongChengReq tongChengReq = TongChengReq.builder()
                .uuid(getBidId())
                .app(setApp(bidRequest.getApp()))
                .device(setDevice(bidRequest.getDevice()))
                .imp(setImp(slot))
                .positionId(slot.getDspSlotCode())
                .jaid(setJaid(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()) {

            tongChengReq.setBidfloor(imp.getBidfloor());
            tongChengReq.setRofit(imp.getRofit());
            tongChengReq.setImpid(imp.getId());
            tongChengReq.setTagid(imp.getTagid());
            return tongChengReq;
        }
        return null;
    }

    private TongChengImpressionReq setImp(Slot slot){
        if (ObjectUtil.isNotEmpty(slot)){
            TongChengImpressionReq tongChengImpressionReq = JSON.parseObject(slot.getDspSlotExt(), TongChengImpressionReq.class);
            tongChengImpressionReq.setHeightRatio(0);
            tongChengImpressionReq.setWidthRatio(0);
            return tongChengImpressionReq;
        }
        return null;
    }

    /**
     * 手动设置 Jaid实体
     *
     * @param device Device
     * @return TongChengJaidReq
     */
    private TongChengJaidReq setJaid(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return TongChengJaidReq.builder()
                    .osv(device.getOsv())
                    .osupdatetime(device.getSystem_update_sec())
                    .carrier(TongChengCarrierNameTypeReqEnum.match(device.getCarrier()))
                    .language(StringUtils.hasText(device.getLanguage()) ? device.getLanguage() : "zh_CN")
                    .countrycode("CN")
                    .sysmemory(ObjectUtil.isNotEmpty(device.getMem_total()) ? String.valueOf(device.getMem_total()) : "0")
                    .sysdisksize(ObjectUtil.isNotEmpty(device.getDisk_total()) ? String.valueOf(device.getDisk_total()) : "0")
                    .timeZone(device.getTime_zone())
                    .deviceStartSec(device.getDevice_start_sec())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return TongChengDeviceReq
     */
    private TongChengDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return TongChengDeviceReq.builder()
                    .ip(device.getIp())
                    .idfa(device.getIdfa())
                    .imei(device.getDid())
                    .oaid(device.getOaid())
                    .adid(device.getDpid())
                    .mac(device.getMac())
                    .deviceType(TongChengDeviceTypeEnum.match(device.getDevicetype()))
                    .os(TongChengOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .network(TongChengConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .operator(TongChengCarrierTypeReqEnum.match(device.getCarrier()))
                    .width(ObjectUtil.isNotEmpty(device.getW()) ? device.getW() : 0)
                    .height(ObjectUtil.isNotEmpty(device.getH()) ? device.getH() : 0)
                    .pixelRatio(device.getPpi())
                    .orientation(TongChengOrientationEnum.match(device.getOrientation()))
                    .brand(device.getMake())
                    .model(device.getModel())
                    .userAgent(device.getUa())
                    .lat(ObjectUtil.isNotEmpty(device.getGeo()) ? ObjectUtil.isNotEmpty(device.getGeo().getLat()) ? device.getGeo().getLat() : 0 : 0)
                    .lon(ObjectUtil.isNotEmpty(device.getGeo()) ? ObjectUtil.isNotEmpty(device.getGeo().getLon()) ? device.getGeo().getLon() : 0 : 0)
                    .imeiMd5(device.getDidmd5())
                    .idfaMd5(device.getIdfamd5())
                    .oaidMd5(device.getOaidmd5())
                    .appStoreVersion(device.getAppstore_ver())
                    .hmsCoreVersion(device.getHmscore())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app App
     * @return TongChengAppReq
     */
    private TongChengAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return TongChengAppReq.builder()
                    .appName(app.getName())
                    .packageName(app.getBundle())
                    .version(app.getVer())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(TongChengReq req, TongChengRes res, BidRequest bidRequest, Slot slot) {
        TongChengDataRes ad = res.getData();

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
                .basePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice().intValue() : 0)
                .nurls(ad.getBidSuccessTrackUrls())
                .build();

        Creative creative = Creative.builder()
                .clickUrl(StringUtils.hasText(ad.getAdJumpUrl()) ? ad.getAdJumpUrl() : StringUtils.hasText(ad.getDownloadUrl()) ? ad.getAdJumpUrl() : null)
                .deeplink(ad.getDeepLinkUrl())
                .title(ad.getTitle())
                .textDesc(ad.getTitle())
                .mini_program_path(ad.getAppUpPath())
                .mini_program_id(ad.getWxAppId())
                .build();

        if (StringUtils.hasText(ad.getTitle()) && StringUtils.hasText(ad.getDescription())){
            creative.setTitle(ad.getTitle());
            creative.setTextDesc(ad.getDescription());
        }else if (StringUtils.hasText(ad.getTitle()) && !StringUtils.hasText(ad.getDescription())){
            creative.setTitle(ad.getTitle());
            creative.setTextDesc(ad.getTitle());
        }else if (StringUtils.hasText(ad.getDescription()) && !StringUtils.hasText(ad.getTitle())){
            creative.setTitle(ad.getDescription());
            creative.setTextDesc(ad.getDescription());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, macroReplace(ad.getImpressionTrackUrls(), slot), TongChengMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, macroReplace(ad.getClickTrackUrls(), slot), TongChengMacroTypeEnum.mappingResult()));

        //是否dp唤起
        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, macroReplace(macroDpSucc(ad.getDeeplinkTrackUrls()), slot), TongChengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, macroReplace(macroDpFail(ad.getDeeplinkTrackUrls()), slot), TongChengMacroTypeEnum.mappingResult()));
        }

        //判断是否下载类
        if (StringUtils.hasText(ad.getDownloadUrl())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, macroReplace(ad.getStartDownloadTrackUrls(), slot), TongChengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, macroReplace(ad.getFinishDownloadTrackUrls(), slot), TongChengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, macroReplace(ad.getStartInstallTrackUrls(), slot), TongChengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, macroReplace(ad.getFinishInstallTrackUrls(), slot), TongChengMacroTypeEnum.mappingResult()));
        }

        if ("image".equals(ad.getMaterialType())) {
            imgs.add(ad.getImgUrl());
            creative.setWidth(ad.getWidth());
            creative.setHeight(ad.getHeight());
        } else if ("video".equals(ad.getMaterialType())) {
            creative.setVideoUrl(ad.getImgUrl());
            creative.setVideoWidth(ad.getWidth());
            creative.setVideoHeight(ad.getHeight());
            creative.setVideoSize(ObjectUtil.isNotEmpty(ad.getVideoSize()) ? ad.getVideoSize().longValue() : 0);
            creative.setDuration(ad.getVideoDuration());
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private List<String> macroReplace(List<String> urls, Slot slot){
        List<String> newUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)){
            TongChengImpressionReq tongChengImp = JSON.parseObject(slot.getDspSlotExt(), TongChengImpressionReq.class);
            urls.forEach(url -> {
                newUrls.add(url.replace("__REQ_WIDTH__", String.valueOf(tongChengImp.getWidth())).replace("__REQ_HEIGHT__", String.valueOf(tongChengImp.getHeight())));
            });
            return newUrls;
        }
        return newUrls;
    }

    private List<String> macroDpSucc(List<String> urls){
        List<String> newUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)){
            urls.forEach(url -> {
                newUrls.add(url.replace("__CALL_RESULT__", String.valueOf(1)));
            });
            return newUrls;
        }
        return newUrls;
    }

    private List<String> macroDpFail(List<String> urls){
        List<String> newUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)){
            urls.forEach(url -> {
                newUrls.add(url.replace("__CALL_RESULT__", String.valueOf(2)));
            });
            return newUrls;
        }
        return newUrls;
    }

    public static void main(String[] args) throws Exception {
        System.out.println(AesUtil.encryptBase64("广告开放平台", "3MMrU47ztd4CQtIA", "adp platform api", "AES/CBC/PKCS5Padding"));

        String encryptOriginalPrice = RSAEncryptUtil.encrypt("1000", "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3mdUbFGJt98j5gFutX7/xhLnZJEFsL/CPJ+HZsQvLyZfRTLycRfhUuU33BUgfFeOeZ0DbkKrJ4kFu1rOvp9po2crjgn4jHkWorjmb+jPJ4ML1/39RX5B5lvQBxL98xLq5JBuFUsyULtMD9AmomR3yjRuJWK2b+KTw89ermCL+wY4XiH9lkSrbrM/zYIgVgnaKRjIa+Hq62t8jDNECDgmjS9p7Vk7WautzG8S4zMshf3BK7fhjVP3tlPjoqH3OyeyJC7tdFxBaj3nQWLFPv8RPpaawFmlqj3hlYU/RcBSYDsv+p82MlqQ7mVwP5MAwhO64EAslB+L55lcrC1HekSlXQIDAQAB");
        String price = URLEncoder.encode(encryptOriginalPrice, "utf-8");
        System.out.println(encryptOriginalPrice);
        System.out.println(price);
        System.out.println(RSAEncryptUtil.decrypt("e4mBeBsxsGH7XKMQ4/PsJbTAPS10CvQhGJWg+5A0tjNBHCSZbaSe8mvITTrqs5W5QlWru6DpqyUg41S0Yr76JDMDqCfMv0ySU++3Jv2YZNOLfS8icgMtXeBVR8wTx1xwaboxEZc1TFzCUYCMaTFuJBvY9CE5BcIJXcqNYINb08vfngtnt1TIdBsK2/QCp25y/J4Y+nhef1eDMcfz6GarvOgmb7HOm4eemp3veU22Ftbz9JrE3/ojrgjI4jfyHeAWcTKUCTRhbUh9yVwpWXdxE0oWl0ufy6kMpucBLZ34nAeToKb5koSwBfBPthjFNp+101ASaTO3+MrY/L1B3aEAZQ==", "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDeZ1RsUYm33yPmAW61fv/GEudkkQWwv8I8n4dmxC8vJl9FMvJxF+FS5TfcFSB8V455nQNuQqsniQW7Ws6+n2mjZyuOCfiMeRaiuOZv6M8ngwvX/f1FfkHmW9AHEv3zEurkkG4VSzJQu0wP0CaiZHfKNG4lYrZv4pPDz16uYIv7BjheIf2WRKtusz/NgiBWCdopGMhr4erra3yMM0QIOCaNL2ntWTtZq63MbxLjMyyF/cErt+GNU/e2U+Oiofc7J7IkLu10XEFqPedBYsU+/xE+lprAWaWqPeGVhT9FwFJgOy/6nzYyWpDuZXA/kwDCE7rgQCyUH4vnmVysLUd6RKVdAgMBAAECggEABLlNIb/ZnP4wVQJSx6ga5qogIBK0fDyWc5Mv3Q7tsaKvA1lBrQVE0+3qcdJBDmMNs6eSGxVvbTeL157mJUZdiAr48dtkXBd2U555xoa7X6t45O2QI5m67JmmoX/VxQPx2Uj4DZu7Rdu0keFp8KkRoknazRB7r4Swfsg4yptiXcKJ6o33LbPwZ7h0wdz9jKGi+q2wqf5LIoinC8amGfX+n3ooOEnMylgOVchUa/TRLHrUXH105qrw3YdiAEELxCZ6046FWHKmhl04DS12X1Jy1fwDZzHFeMdYZeMMqQ46UtxgEohWAAD5aQUA4tjU6QHboYm5mX2OwcPPjZKCp6VgQQKBgQD5VjxDyMjuWWPZAXU4kZaglvCzfPaa2JaWlrIcxyu8xdT5FZKfUlFORizPwABIWUSKscRAzc2ahqrvsDmHgXUX5EcFWSuKJOYgl319pvzkmPMWjbTx0YGTbVjTsPHEzhqcK6NwyxK+3YXmCO5rnJVgysJpk39mPvgEY5/aY6096wKBgQDkWNaxxY294ahTPnzUV7nqzOJRUDbgGvZyYs1QVl05sSQPSim4sSDec2DA4MOaX3tD18c78ZOw9jwqc1GgyvCVdhhK3t6DlwuPyT/YXnpr1O5Lsym6u+VIx+hGC3K2kOUv9qHtEKoinmgEWxvMt2AS1raQY1rzwqQLhfdQvNav1wKBgH9l7pj76J7QkdH5irmCuiIHvakYOrDX5em/yfYmVlS4CJ/Uw/wgBWcnOBJWmk5dPkZXml06Ssmf8YtS0bJJFVlFzHwRGcwWGnegsAAZ6LGs7NgjQ8cjMz/u6SoRCRdz7+jH61Tgjg10BsyI17moYjL4pulm8ft+RR+I/86Ii6ZNAoGAUw61WQhAnFaeQVkzUpFuQKexkl4Y978W8Vha0eP4GOoD8cPKFTHogMF66e1XeKlOTskH4Rfn3rBSBibYBCKNC/Beua0DRt4ECJLtNCh5YwuaedJ7VT7PEYAVTpUPbrSZiK6vC2nKWLlBoIP7QqVYvsF2umJJTOz5em+KG8X0WRUCgYEA03T6Sx5QwG93pKqBAuTqmuSDt+7Td3NTODkc3fY+wUwcVulOlOaGM2fvzaQ5MXi7Gaee9VBE0le5LdqIpRXsXBrJiUxlw6NyQ/eDGp0x+xhI1QtBgDOU6cVAkSdkEomFE9QOY1NSD1MMvTGNILEMXv8JTIqSJSk+BpTfwkZNXtg="));
    }
}
