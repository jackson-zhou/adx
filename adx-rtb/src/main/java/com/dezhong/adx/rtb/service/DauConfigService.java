package com.dezhong.adx.rtb.service;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.bean.index.UniformPutDauConfig;

import java.util.List;

public interface DauConfigService {

    String calcHashKey(String userId);

    String bucketPrefix();

    void calcProportionDau();

    /**
     * 计算小时Dau
     */
    void calcHourDau();

    /**
     * 查询 DSP 广告位的DAU配置
     * @return
     */
    List<DspDauConfig> selectDauConfig();

    /**
     * @param uniformPut 是否匀速投放0是1否
     */
    List<UniformPutDauConfig> selectUniformPut(Integer uniformPut);
}
