package com.dezhong.adx.rtb.manager.dayima.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/24 15:54
 */
@Data
public class DaYiMaBidRes {
    /**
     * DSP生成的单次出价id
     */
    private String id;
    /**
     * DSP生成的素材校验id
     */
    private String adid;
    /**
     * 对应请求中的imp的id
     */
    private String impid;
    /**
     * 竞价价格，单位：分/千次曝光（人民币），即CPM。非竞价广告无此字段
     */
    private Double price;
    /**
     * 竞价成功回调，并通过宏替换%%WIN_PRICE%%提供二价。非竞价广告无此字段。处理成功，需要给返回状态码200，并返回SUCCESS字符串。
     */
    private String nurl;
    /**
     * 素材对象
     */
    private List<DaYiMaAdmRes> adms;
}
