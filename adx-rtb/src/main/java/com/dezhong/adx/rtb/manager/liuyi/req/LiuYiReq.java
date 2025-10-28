package com.dezhong.adx.rtb.manager.liuyi.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.liuyi.req.bean.*;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2023/3/29 15:46.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiReq{
    /**
     * 应用id(在广告平台申请)
     */
    private String appId;
    /**
     * 采用AES方式对AdRequest json字符串进行加密aes(secretKey,adrequest)，秘钥在广告平台申请
     */
    private String md;
}
