package com.dezhong.adx.rtb.manager.baixun;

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
import com.dezhong.adx.rtb.manager.baixun.req.BaiXunReq;
import com.dezhong.adx.rtb.manager.baixun.res.BaiXunRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class BaiXunRequestServiceImpl extends RequestService {
    @Resource
    private BaiXunParamAdapter baiXunParamAdapter;

    @Override
    @SentinelResource("BaiXunRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            BaiXunReq requestDTO = baiXunParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("baixun slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);
//            String content = "{ \"error_code\": 0, \"requestid\": \"1550219087643\", \"bidid\": \"1550219087643_ret\", \"seatbid\": [ { \"bid\": [ { \"impid\": \"ios-find-feeds\", \"adid\": \"620002\", \"mid\": \"720000\", \"price\": 1100, \"nurl\": \"\", \"banner\": null, \"native_ad\": { \"title\": \"标题\", \"desc\": \"内容很长很长。。。。。。。。\", \"images\": [ { \"sn\": 0, \"imageurl\": \"https://timgsa.baidu.com/timg?image&quality=80&size=b9999_10000&sec=1552283482551&di=de59f79706fe09fb953421e0442893b7&imgtype=0&src=http%3A%2F%2Fimg.zcool.cn%2Fcommunity%2F010b8258ad3c30a801219c7757d4af.jpg%401280w_1l_2o_100sh.jpg\", \"w\": 640, \"h\": 360 } ] }, \"video\": null, \"app\": { \"name\":\"蚂蚁快报\", \"bundle\":\"com.benxiang.antnews\", \"ver\":\"3.2.0\", \"downloadtrack\":[\"http://www.baidu.com\"], \"installtrack\":[\"http://www.baidu.com\"], \"downloadstarttrack\":[\"http://www.baidu.com\"], \"installstarttrack\":[\"http://www.baidu.com\"] }, \"imp\": [ \"http://testin.vipliangmei.com/imp?el=ax&ct2=&ec=p86YiJ7X-hpOoJisnmlaYW94g-CgN1BDnKoibMgLDwFiTlfpcIX0awjr5m0n0_4HEghRlUwnaxNZNpp3Bo8FjM8T9j0csepY0dDQSn-jRny1SuQD0GrQ6Ua_HV1a_V-5eOuGucgUlBVtTDBtyZ0pMVQuTUIJ1qnqCao5-UDv59-oKziWGrdTP8m-LCqKnrDM8RxXy_zuYG2mqJeo8S-yi6G_0o1BIElHT8F3MF7_2v0TuGnD_aahgYkh7dFl6GU61pMNMBueHjyGxSlDzHwRisk\", \"https://www.baidu.com\" ], \"clk\": [ \"https://www.baidu.com\" ], \"clickaction\": 0, \"landing\": \"http://testin.vipliangmei.com/clk?el=ax&pzx=__clk_x__&pzy=__clk_y__&ec=p86YiJ7X-hpOoJisnmlaYW94g-CgN1BDnKoibMgLDwFiTlfpcIX0awjr5m0n0_4HEghRlUwnaxNZNpp3Bo8FjM8T9j0csepY0dDQSn-jRny1SuQD0GrQ6Ua_HV1a_V-5eOuGucgUlBVtTDBtyZ0pMVQuTUIJ1qnqCao5-UDv59-oKziWGrdTP8m-LCqWkPDH_Cd4yefkIXWtqJao7SH0jbiEktFBdhEWEZY2d0C7wdEGuCLd&rd=https%3A%2F%2Fwww.baidu.com\", \"source\": \"3\", \"sourceicon\": \"\", \"deeplink\": \"\" } ] } ] }";
//            String content = "{ \"error_code\": 0, \"requestid\": \"12345678\", \"seatbid\": [ { \"bid\": [ { \"impid\": \"12345678imp\", \"adid\": \"\", \"price\": 200, \"nurl\": \"http://nurl.dsp.com/\", \"banner\": { \"imageurl\": \"http://image.adxliangmei.com/im1.jpg\", \"w\": 640, \"h\": 100, \"html\": \"\" }, \"native_ad\": null, \"video\": null, \"app\": { \"name\": \"douyin\", \"bundle\": \"com.douyin.app\", \"icon\": \"http://img.douyin.com/\", \"ver\": \"2.3.4\", \"downloadstarttrack\": [ \"http://track.douin.com/dw\" ], \"downloadtrack\": [ \"http://track.douin.com/dw\" ], \"installstarttrack\": [ \"http://track.douin.com/install\" ], \"installtrack\": [ \"http://track.douin.com/install\" ] }, \"imp\": [ \"http://imp.com/1\", \"http://imp.com/2\" ], \"clk\": [ \"http://clk.com/1\", \"http://clk.com/2\" ], \"clickaction\": 1, \"landing\": \"http://cdn.woso100.com/cdn/antnews.apk\", \"source\": \"lmad\", \"sourceicon\": \"http://lmad\", \"deeplink\": \"test deeplink\" } ] } ] }";
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("baixun,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            BaiXunRes reponseDTO = JSON.parseObject(content, BaiXunRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid()) && ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0)) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid()) &&
                    ObjectUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getSeatbid().get(0).getBid().get(0).getImp())) {
                adxBidResponses.add(baiXunParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[baixun] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[baixun] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : null;
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req){
        BaiXunReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), BaiXunReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
             elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
      }
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json;charset=utf-8");
        header.put("Accept", "application/json;charset=utf-8");
        String content = NetUtil.httpPost(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), requestDTO, header);
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);
    }
}
