package com.dezhong.adx.rtb.manager.jugao.res;


import com.dezhong.adx.rtb.manager.jugao.res.bean.JuGaoAdRes;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/03/18.
 */
@Data
public class JuGaoRes {

    /** 200：成功获取广告；
     204：无广告填充；
     40X：请求流量异常，请参照文档确认请求字段或
     沟通媒介 */
    private Integer returncode;
    /** 广告位唯一标识 */
    private String adid;
    /** 返回广告数量*/
    private String adnum;
    /** 无广告返回空 */
    private List<JuGaoAdRes> ads;





}
