package com.dezhong.adx.admin.controller.module.reqrtb;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.controller.bean.req.adxrtb.RequestGeneratorReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetBrandModelListRes;
import com.dezhong.adx.admin.support.R;
import com.dezhong.adx.admin.util.NetUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/req/dsp")
@Api(tags = "模拟请求")
public class DspRequestGeneratorController {

    @Resource
    private StringRedisTemplate redis;


    // 模拟请求预算。
    @PostMapping("testBidding")
    @ApiOperation(value = "模拟请求", httpMethod = "POST")
    public R<JSONObject> testBidRequest(@RequestBody RequestGeneratorReq req) throws Exception {
        String path = redis.opsForValue().get(RedisConstants.REQUEST_GENERATOR_PATH);
        HashMap<String, String> head = new HashMap<>();
        head.put("Content-Type","application/json;charset=UTF-8");
        String s = NetUtil.httpPost(path + "/req/dsp/testBidding", req,head);
        return R.ok(JSON.parseObject(s));
    }


    public static void main(String[] args) {
        RequestGeneratorReq req = new RequestGeneratorReq();
        req.setDspId(2026);
        req.setJson("{ \"appBundle\": \"com.oppo.market\", \"appId\": 91882, \"appName\": \"realme软件商店\", \"appVer\": \"\", \"brand\": \"OPPO\", \"carrier\": 0, \"channelId\": 1016, \"connectionType\": 2, \"deviceType\": 1, \"flagLog\": true, \"h\": 1600, \"imei\": \"\", \"ip\": \"183.251.224.45\", \"model\": \"RMX2200\", \"oaid\": \"A8539E8467BF4C1E9CFFD23383D1208Cf2f5ba215821b8b5c6912133667240b2\", \"os\": \"ANDROID\", \"osv\": \"10\", \"packageNames\": \"com.xingjiabi.shengsheng\", \"queryWord\": \"他趣\", \"reqStartTime\": 0, \"slotId\": 9188203, \"ua\": \"\", \"w\": 720 }");

        HashMap<String, String> head = new HashMap<>();
        head.put("Content-Type","application/json;charset=UTF-8");
        String s = NetUtil.httpPost("http://123.56.162.212:8085" + "/req/dsp/testBidding", req,head);
        System.out.println("xxxxxxxxxxxxxxxxx");
    }

}
