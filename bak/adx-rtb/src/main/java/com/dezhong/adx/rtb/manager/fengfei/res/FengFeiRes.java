package com.dezhong.adx.rtb.manager.fengfei.res;

import com.dezhong.adx.rtb.manager.fengfei.res.bean.FengFeiAdRes;
import com.dezhong.adx.rtb.manager.fengfei.res.bean.FengFeiErrRes;
import com.dezhong.adx.rtb.util.AesUtil;
import lombok.Data;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

/**
 * @author by szl Created on 2022/11/21 11:44.
 */
@Data
public class FengFeiRes {
    /**
     * 应用 ID
     */
    private String appid;
    /**
     * 广告对象(Ad)数组，与request.imp 对应
     */
    private List<FengFeiAdRes> ads;
    /**
     * 凤飞引擎错误信息
     */
    private FengFeiErrRes err;


    public static void main(String[] args) {
        System.out.println(Base64.getUrlEncoder().withoutPadding().encodeToString(AesUtil.encrypt("12.56".getBytes(StandardCharsets.UTF_8), "ifengffapikey123".getBytes(StandardCharsets.UTF_8), "".getBytes(StandardCharsets.UTF_8), "AES/ECB/PKCS5Padding")));
        System.out.println(AesUtil.encryptBase64("12.56", "ifengffapikey123", "", "AES/ECB/PKCS5Padding"));
    }
}
