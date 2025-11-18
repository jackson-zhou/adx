package com.dezhong.adx.rtb.controller.yueyou;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.yueyou.req.YueYouReq;
import com.dezhong.adx.rtb.controller.yueyou.res.YueYouRes;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 阅友
 * @author Szl
 * @date 2022/7/28 14:09
 */
@RestController
@RequestMapping("/youyue")
public class YueYouController extends BaseBidController {

    public static void main(String[] args) {
//        Map<String, String> header = new HashMap<>();
//        header.put("Content-Type", "application/json;charset=utf-8");
//        header.put("Accept-Encoding", "gzip");
//        header.put("Content-Encoding", "gzip");
//        String content = NetUtil.httpPost(null, "http://123.56.162.212:8085/youyue/bid", "{ \"cpid\": \"\", \"placeid\": \"10001\", \"appid\": \"\", \"appkey\": \"\", \"extra\": \"\", \"secret\": \"\", \"bidfloor\": 1, \"type\": 0, \"bidtype\": 1, \"requestid\": \"nsfJajgnFZqUkQlnrsapi1685448005\", \"imp\": { \"h\": 338, \"w\": 690 }, \"app\": { \"name\": \"阅友免费小说\", \"ver\": \"4.3.8\", \"gid\": \"\", \"bundle\": \"com.yueyou.adreader\", \"appstoreversion\": \"\", \"appscheme\": \"\", \"publisher\": \"\" }, \"device\": { \"platform\": 2, \"androidid\": \"cddd8c00d44c7068\", \"androididmd5\": \"b54aca26b6035767d31b8b9c77508a39\", \"ua\": \"Mozilla/5.0 (Linux; Android 11; Redmi Note 8 Build/RKQ1.201004.002; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/97.0.4692.98 Mobile Safari/537.36\", \"devicetype\": 0, \"os\": \"android\", \"osv\": \"11\", \"dpi\": \"440\", \"ppi\": \"440\", \"density\": \"2.75\", \"orientation\": \"1\", \"h\": 2130, \"w\": 1080, \"carrier\": \"0\", \"connectiontype\": 2, \"applist\": \"\", \"idfa\": \"\", \"idfamd5\": \"\", \"idfv\": \"\", \"idfvmd5\": \"\", \"mac\": \"\", \"macmd5\": \"\", \"make\": \"xiaomi\", \"model\": \"Redmi Note 8\", \"imei\": \"\", \"imeimd5\": \"\", \"oaid\": \"bcb5ca65b712cf2a\", \"oaidmd5\": \"0e7459b5e6154fd2d4cd5029aacda4fa\", \"brand\": \"xiaomi\", \"ipv4\": \"222.128.108.249\", \"ipv6\": \"\", \"mac3\": \"\", \"mac4\": \"\", \"bootmark\": \"25b0bf61-c9c2-451e-9dba-22d783ff7bde\\n\", \"updatemark\": \"14857876.499999998\", \"boottime\": \"\", \"devicename\": \"\", \"devicenamemd5\": \"\", \"memory\": \"\", \"harddisk\": \"\", \"timezone\": \"\", \"caid\": \"\", \"aaid\": \"\", \"language\": \"zh\", \"lat\": 0, \"lon\": 0, \"startuptime\": \"\", \"updatetime\": \"\", \"vivostorever\": \"\", \"oppostorever\": \"\", \"vercodeofhms\": \"\", \"vercodeofag\": \"\", \"iosinittime\": \"\", \"iosupdateios\": \"\", \"country\": \"\", \"machine\": \"\", \"hardwaremodelversion\": \"\" } }", header);
//        System.out.println(content);
    }

    @Resource
    private ChannelMapIndex channelMapIndex;

    @PostMapping(value = "bid")
    public YueYouRes handleBidRequest(@RequestBody YueYouReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;

        YueYouRes res = new YueYouRes();
        try {
            BidRequest bidRequest = YueYouBidAdapter.getBidRequest(req, channelMapIndex.getAll());
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            BidResponse bidResponse = biddingService.bidding(bidRequest);
            if (flagLog) {
                log.info("yueyou slotId:{}, req:{}", channelMapIndex.get(req.getPlaceid()), JSON.toJSONString(req));
            }
            if (ObjectUtil.isEmpty(bidResponse)) {
                res.setFlag(true);
                res.setCode(1);
                res.setMessage("请求成功，暂无素材填充。");
                return res;
            }


            res.setFlag(true);
            res.setCode(0);
            res.setMessage("请求成功，填充素材。");
            res.setData(YueYouBidAdapter.setBidRes(bidRequest, bidResponse, req, res));
            if (flagLog) {
                log.info("yueyou,slot:{},slotCode:{},res:{},", bidRequest.getImp().get(0).getTagid(), bidResponse.getSlot().getDspSlotCode(), JSON.toJSONString(res));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            return res;
        } catch (Exception e) {
            elog.error("yueyou bid error:{}", e.getMessage(), e);
            response.setStatus(500);

            res.setFlag(false);
            res.setCode(3);
            res.setMessage("请求异常，联系管理员。");
            return res;
        }
    }
}
