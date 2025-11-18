package com.dezhong.adx.rtb.manager.zyyd;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.zyyd.req.ZyydReq;
import com.dezhong.adx.rtb.manager.zyyd.res.ZyydRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * 章鱼移动：DOC http://doc.adintl.cn/#!publisher/octopus_api.md
 *
 * @author by cjf on 2021/05/26.
 */
@Component
public class ZyydRequestServiceImpl extends RequestService {

    @Resource
    private ZyydParamAdapter zyydParamAdapter;

    @Override
    @SentinelResource("ZyydRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            ZyydReq requestDTO = zyydParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("zyyd slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            String requestStr = JSON.toJSONString(requestDTO);
            String content = NetUtil.httpGet(slot.getDspName(), slot.getBidUrl(), JSON.parseObject(requestStr));
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("zyyd,slot:{},res:{}", slot.getDspSlotCode(), content);
            }

//            String content = "{ \"code\": 0, \"resp_id\": \"87850d203e314ca78bef4235d95dbf1c\", \"data\": { \"ads\": [ { \"id\": \"648d8ec2642c4febb902682a02925627\", \"ad_type\": 1, \"native\": { \"assets\": [ { \"id\": 0, \"img\": { \"url\": \"https://x.xxxxx.xx/creatives-assets/prod/feupload/user/3qok7/f8132c80-fcad-11eb-b627-030776f72f2f.jpg\", \"w\": 640, \"h\": 960, \"type\": 3 } }, { \"id\": 1, \"title\": { \"text\": \"标题信息\" } }, { \"id\": 2, \"data\": { \"text\": \"描述信息\" } }, { \"id\": 6, \"video\": { \"duration\": 22, \"cover_url\": \"https://xxx.jpg\", \"video_url\": \"https://xxx.mp4\", \"event_imp\": [ { \"event\": 4, \"imp\": [ \"http://127.0.0.1:20009/video/complete\" ] }, { \"event\": 1, \"imp\": [ \"http://127.0.0.1:20009/video/quarter\" ] }, { \"event\": 2, \"imp\": [ \"http://127.0.0.1:20009/video/half\" ] }, { \"event\": 3, \"imp\": [ \"http://127.0.0.1:20009/video/treequarter\" ] }, { \"event\": 5, \"imp\": [ \"http://127.0.0.1:20009/video/paused\" ] }, { \"event\": 6, \"imp\": [ \"http://127.0.0.1:20009/video/quit\" ] } ], \"cover_width\": 640, \"cover_height\": 960 }, \"required\": 1 } ], \"link\": { \"url\": \"https://x.xxxxx.xx/stage/download.html?url=xxxxxx\", \"fallback\": \"https://x.xxxxx.xx/stage/download.html?url=xxxxxx\", \"clicktrackers\": [ \"http://127.0.0.1:20009/clk?ex=xxxxxx\" ] }, \"imptrackers\": [ \"http://127.0.0.1:20009/win?ads=s2s&ex=xxxxxx\" ], \"wx_mini_user\": \"setWx_mini_user test\", \"wx_mini_path\": \"setWx_mini_path test\", \"download_track_urls\": [ \"https://x.xxxxx.xx/dd1?code=0&rid=87850d203e314ca78bef4235d95dbf1c\" ], \"downloaded_track_urls\": [ \"https://x.xxxxx.xx/dd2?code=0&rid=87850d203e314ca78bef4235d95dbf1c\" ], \"installed_track_urls\": [ \"https://x.xxxxx.xx/i1?code=0&rid=87850d203e314ca78bef4235d95dbf1c\" ], \"open_track_urls\": [ \"https://x.xxxxx.xx/o1?code=0&rid=87850d203e314ca78bef4235d95dbf1c\" ], \"deeplinktrackers\": [ { \"event\": 103, \"imp\": [ \"http://127.0.0.1:20009/deepLink?ex=xxxxxx\", \"https://x.xxxxx.xx/dp?code=103&rid=87850d203e314ca78bef4235d95dbf1c\" ] } ] }, \"price\": 5013, \"adid\": \"10698\" } ] } }";

            List<BidResponse> adxBidResponses = new ArrayList<>();
            ZyydRes reponseDTO = JSON.parseObject(content, ZyydRes.class);
            if (reponseDTO.getCode() == 0 && ObjectUtil.isNotEmpty(reponseDTO.getData())
                    && CollectionUtil.isNotEmpty(reponseDTO.getData().getAds())) {
                adxBidResponses.add(zyydParamAdapter.getResponse(requestDTO, reponseDTO.getData().getAds().get(0), bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[zyyd] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[zyyd] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0";
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        ZyydReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), ZyydReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
             elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
      }
        String requestStr = JSON.toJSONString(requestDTO);
        String content = NetUtil.httpGet(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), JSON.parseObject(requestStr));
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);
    }
}
