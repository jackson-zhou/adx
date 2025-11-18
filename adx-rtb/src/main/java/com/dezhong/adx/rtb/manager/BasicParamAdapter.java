package com.dezhong.adx.rtb.manager;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.FeedbackReq;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import com.dezhong.adx.rtb.util.AesUtil;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.*;

/**
 * @author by cjf on 2020/11/03.
 */

public abstract class BasicParamAdapter<Q, S> {

    protected Map<String, MacroEnum> mappingResult = new HashMap<>();

    private static final Map<String, Integer> osvChart = new HashMap<>();
    // https://www.theiphonewiki.com/wiki/Models
    private static final Map<String, String> iosInternalName = new HashMap<>();

    static {
        iosInternalName.values();
        osvChart.put("13.0", 33);
        osvChart.put("13", 33);
        osvChart.put("12", 31);
        osvChart.put("12.0", 31);
        osvChart.put("11", 30);
        osvChart.put("11.0", 30);
        osvChart.put("10", 29);
        osvChart.put("10.0.0", 29);
        osvChart.put("10.0", 29);
        osvChart.put("9", 28);
        osvChart.put("9.0", 28);
        osvChart.put("8.1.0", 27);
        osvChart.put("8.1", 27);
        osvChart.put("8.0.0", 26);
        osvChart.put("8.0", 26);
        osvChart.put("7.1.0", 25);
        osvChart.put("7.1.1", 25);
        osvChart.put("7.1.2", 25);
        osvChart.put("7.1.3", 25);
        osvChart.put("7.1", 25);
        osvChart.put("7.0", 24);
        osvChart.put("7.0.5", 24);
        osvChart.put("7.0.0", 24);
        osvChart.put("6", 23);
        osvChart.put("6.0", 23);
        osvChart.put("6.0.1", 23);
        osvChart.put("6.0.0", 23);
        osvChart.put("6.0.2", 23);
        osvChart.put("6.0.3", 23);
        osvChart.put("5.1.0", 22);
        osvChart.put("5.1", 22);
        osvChart.put("5.0.0", 21);
        osvChart.put("5", 21);
        iosInternalName.put("iphone1,1","M68AP");
        iosInternalName.put("iphone1,2","N82AP");
        iosInternalName.put("iphone2,1","N88AP");
        iosInternalName.put("iphone3,1","N90AP");
        iosInternalName.put("iphone3,2","N90bAP");
        iosInternalName.put("iphone3,3","N92AP");
        iosInternalName.put("iphone4,1","N94AP");
        iosInternalName.put("iphone5,1","N41AP");
        iosInternalName.put("iphone5,2","N42AP");
        iosInternalName.put("iphone5,3","N48AP");
        iosInternalName.put("iphone5,4","N49AP");
        iosInternalName.put("iphone6,1","N51AP");
        iosInternalName.put("iphone6,2","N53AP");
        iosInternalName.put("iphone7,2","N61AP");
        iosInternalName.put("iphone7,1","N56AP");
        iosInternalName.put("iphone9,1","D10AP");
        iosInternalName.put("iphone9,2","D11AP");
        iosInternalName.put("iphone9,3","D101AP");
        iosInternalName.put("iphone9,4","D111AP");
        iosInternalName.put("iphone10,1","D20AP");
        iosInternalName.put("iphone10,2","D21AP");
        iosInternalName.put("iphone10,3","D22AP");
        iosInternalName.put("iphone10,4","D201AP");
        iosInternalName.put("iphone10,5","D211AP");
        iosInternalName.put("iphone10,6","D221AP");
        iosInternalName.put("iphone11,8","N841AP");
        iosInternalName.put("iphone11,2","D321AP");
        iosInternalName.put("iphone11,6","D331pAP");
        iosInternalName.put("iphone11,4","D331AP");
        iosInternalName.put("iphone12,1","N104AP");
        iosInternalName.put("iphone12,3","D421AP");
        iosInternalName.put("iphone12,5","D431AP");
        iosInternalName.put("iphone12,8","D79AP");
        iosInternalName.put("iphone13,1","D52gAP");
        iosInternalName.put("iphone13,2","D53gAP");
        iosInternalName.put("iphone13,3","D53pAP");
        iosInternalName.put("iphone13,4","D54pAP");
        iosInternalName.put("iphone14,4","D16AP");
        iosInternalName.put("iphone14,5","D17AP");
        iosInternalName.put("iphone14,2","D63AP");
        iosInternalName.put("iphone14,3","D64AP");
        iosInternalName.put("iphone14,6","D49AP");
        iosInternalName.put("iphone14,7","D27AP");
        iosInternalName.put("iphone14,8","D28AP");
        iosInternalName.put("iphone15,2","D73AP");
        iosInternalName.put("iphone15,3","D74AP");
        iosInternalName.put("iphone15,4","D37AP");
        iosInternalName.put("iphone15,5","D38AP");
        iosInternalName.put("iphone16,1","D83AP");
        iosInternalName.put("iphone16,2","D84AP");
        iosInternalName.put("ipad1,1","K48AP");
        iosInternalName.put("ipad2,1","K93AP");
        iosInternalName.put("ipad2,2","K94AP");
        iosInternalName.put("ipad2,3","K95AP");
        iosInternalName.put("ipad2,4","K93AAP");
        iosInternalName.put("ipad2,5","P105AP");
        iosInternalName.put("ipad2,6","P106AP");
        iosInternalName.put("ipad2,7","P107AP");
        iosInternalName.put("ipad3,1","J1AP");
        iosInternalName.put("ipad3,2","J2AP");
        iosInternalName.put("ipad3,3","J2AAP");
        iosInternalName.put("ipad3,4","P101AP");
        iosInternalName.put("ipad3,5","P102AP");
        iosInternalName.put("ipad3,6","P103AP");
        iosInternalName.put("ipad4,1","J71AP");
        iosInternalName.put("ipad4,2","J72AP");
        iosInternalName.put("ipad4,3","J73AP");
        iosInternalName.put("ipad4,4","J85AP");
        iosInternalName.put("ipad4,5","J86AP");
        iosInternalName.put("ipad4,6","J87AP");
        iosInternalName.put("ipad4,7","J85mAP");
        iosInternalName.put("ipad4,8","J86mAP");
        iosInternalName.put("ipad4,9","J87mAP");
        iosInternalName.put("ipad5,1","J96AP");
        iosInternalName.put("ipad5,2","J97AP");
        iosInternalName.put("ipad5,3","J81AP");
        iosInternalName.put("ipad5,4","J82AP");
        iosInternalName.put("ipad6,7","J98aAP");
        iosInternalName.put("ipad6,8","J99aAP");
        iosInternalName.put("ipad6,3","J127AP");
        iosInternalName.put("ipad6,4","J128AP");
        iosInternalName.put("ipad7,1","J120AP");
        iosInternalName.put("ipad7,2","J121AP");
        iosInternalName.put("ipad7,3","J207AP");
        iosInternalName.put("ipad7,4","J208AP");
        iosInternalName.put("ipad7,5","J71bAP");
        iosInternalName.put("ipad7,6","J72bAP");
        iosInternalName.put("ipad7,11","J171AP");
        iosInternalName.put("ipad7,12","J172AP");
        iosInternalName.put("ipad8,1","J317AP");
        iosInternalName.put("ipad8,2","J317xAP");
        iosInternalName.put("ipad8,3","J318AP");
        iosInternalName.put("ipad8,4","J318xAP");
        iosInternalName.put("ipad8,5","J320AP");
        iosInternalName.put("ipad8,6","J320xAP");
        iosInternalName.put("ipad8,7","J321AP");
        iosInternalName.put("ipad8,8","J321xAP");
        iosInternalName.put("ipad8,9","J417AP");
        iosInternalName.put("ipad8,10","J418AP");
        iosInternalName.put("ipad8,11","J420AP");
        iosInternalName.put("ipad8,12","J421AP");
        iosInternalName.put("ipad11,1","J210AP");
        iosInternalName.put("ipad11,2","J211AP");
        iosInternalName.put("ipad11,3","J217AP");
        iosInternalName.put("ipad11,4","J218AP");
        iosInternalName.put("ipad11,6","J171aAP");
        iosInternalName.put("ipad11,7","J172aAP");
        iosInternalName.put("ipad12,1","J181AP");
        iosInternalName.put("ipad12,2","J182AP");
        iosInternalName.put("ipad13,1","J307AP");
        iosInternalName.put("ipad13,2","J308AP");
        iosInternalName.put("ipad13,4","J517AP");
        iosInternalName.put("ipad13,5","J517xAP");
        iosInternalName.put("ipad13,6","J518AP");
        iosInternalName.put("ipad13,7","J518xAP");
        iosInternalName.put("ipad13,8","J522AP");
        iosInternalName.put("ipad13,9","J522xAP");
        iosInternalName.put("ipad13,10","J523AP");
        iosInternalName.put("ipad13,11","J523xAP");
        iosInternalName.put("ipad13,16","J407AP");
        iosInternalName.put("ipad13,17","J408AP");
        iosInternalName.put("ipad13,18","J271AP");
        iosInternalName.put("ipad13,19","J272AP");
        iosInternalName.put("ipad14,1","J310AP");
        iosInternalName.put("ipad14,2","J311AP");
        iosInternalName.put("ipad14,3","J617AP");
        iosInternalName.put("ipad14,4","J618AP");
        iosInternalName.put("ipad14,5","J620AP");
        iosInternalName.put("ipad14,6","J621AP");
    }



    protected static String getBidId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public abstract Q getRequest(BidRequest bidRequest, Slot slot);

    public abstract BidResponse getResponse(Q req, S res, BidRequest bidRequest, Slot slot);

    protected Track macroSubstitution(EventTypeEnum eventType) {
        return macroSubstitution(eventType, null, mappingResult, null);
    }

    protected Track macroSubstitution(EventTypeEnum eventType, List<String> callback) {
        return macroSubstitution(eventType, callback, mappingResult, null);
    }

    protected Track macroSubstitution(EventTypeEnum eventType, List<String> callback, Map<String, MacroEnum> mappingResult) {
        return macroSubstitution(eventType, callback, mappingResult, null);
    }

    protected Track macroSubstitution(EventTypeEnum eventType, Map<String, String> mappingValue, List<String> callback) {
        return macroSubstitution(eventType, callback, mappingResult, mappingValue);
    }

    protected static Track macroSubstitution(EventTypeEnum eventType, List<String> callback,
                                             Map<String, MacroEnum> mappingResult, Map<String, String> mappingValue) {
        if (CollectionUtils.isEmpty(callback)) {
            return Track.builder().event(eventType).build();
        }
        if (ObjectUtils.isEmpty(mappingResult) && ObjectUtils.isEmpty(mappingValue)) {
            return Track.builder().event(eventType).urls(callback).build();
        }

        List<String> target = new ArrayList<>();
        for (String url : callback) {
            String data = url;
            if (!StringUtils.hasText(data)) {
                continue;
            }

            if (!ObjectUtils.isEmpty(mappingResult)) {
                for (String key : mappingResult.keySet()) {
                    MacroEnum macro = mappingResult.get(key);
                    data = data.replace(key, macro.getMarco());
                }
            }
            if (!ObjectUtils.isEmpty(mappingValue)) {
                for (String key : mappingValue.keySet()) {
                    String value = mappingValue.get(key);
                    data = data.replace(key, value);
                }
            }
            target.add(data);
        }
        return Track.builder().event(eventType).urls(target).build();
    }

    public String encryptCallbackExt(FeedbackReq req) {
        return AesUtil.encryptBase64(JSON.toJSONString(req), AesUtil.KEY);
    }

    public String decryptCallbackExt(String ext) {
        return Objects.requireNonNull(AesUtil.decryptBase64(ext, AesUtil.KEY));
    }

    protected static String urlencoder(String key) {
        try {
            if (StringUtils.hasText(key)) {
                return URLEncoder.encode(key, "UTF-8");
            }
        } catch (UnsupportedEncodingException e) {
            return "";
        }
        return "";
    }

    protected <T> Track matchReportUrl(EventTypeEnum eventType, T trackType, Map<T, List<String>> trackMap) {
        if (CollectionUtil.isNotEmpty(trackMap) && trackMap.containsKey(trackType)) {
            return macroSubstitution(eventType, trackMap.get(trackType), mappingResult);
        }
        return Track.builder().event(eventType).build();
    }

    public int matchOsl(String osv) {
        if (StringUtils.hasText(osv)) {
            return osvChart.getOrDefault(osv, 0);
        }
        return 0;
    }

    public String matchIosInternalName(String model){
        if (StringUtils.hasText(model)) {
            return iosInternalName.getOrDefault(model.toLowerCase(), null);
        }
        return null;
    }

    public Collection<String> getIosInternalValues(){
        return iosInternalName.values();
    }
}
