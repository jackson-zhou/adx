package com.dezhong.adx.rtb.manager.guangdiantong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/30 11:59
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GuangDianTongMediaBeanReq {
    /**
     * 在联盟平台创建媒体时分配的应用ID。不填写或填写错误将不返回广告。
     */
    private String app_id;
    /**
     * 应用包名。不填写或填写错误将不返回广告。请求填写包名要与注册媒体时填写保持一致，不一致将无广告返回。
     */
    private String app_bundle_id;
}
