package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 17:05
 */
@Data
public class KuaiShouAdTrackInfoBeanRes {
    /**
     * 监控行为
     * 1：广告展现
     * 2：广告点击
     */
    private Integer type;
    /**
     * 第三方监控 url，需要进行以下宏替换，获取不到则替换为空字符串。
     * "   MAC   ";	// mac 原始值
     * "   MAC2   ";	// mac md5
     * "   MAC3   ";	// mac 去掉分隔符后的 md5
     * "   ANDROIDID   ";
     * // androidId 原始值
     * "   ANDROIDID2   ";	//
     * androidId md5 值
     * "   ANDROIDID3   ";	//
     * androidId 的 sha1 值
     * "   IMEI   ";	// imei 原始值
     * " IMEI2 "; // imei md5 小写
     * "   IMEI3   ";	// imei
     * 的 sha1 值
     * "	OAID	";	// oaid 原始值
     * <p>
     * "   IDFA   ";	// idfa 原始值
     * " IDFA2 "; // idfa MD5 大写
     * "   IDFA3   ";	// idfa
     * 的 sha1 值
     * <p>
     * "   TS   ";   // 客户端时间戳(单位：毫秒)
     */
    private List<String> url;
}
