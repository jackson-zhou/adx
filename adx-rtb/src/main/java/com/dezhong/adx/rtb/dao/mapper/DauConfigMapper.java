package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.index.DspDauProportionConfig;
import com.dezhong.adx.rtb.bean.index.UniformPutDauConfig;
import com.dezhong.adx.rtb.dao.entity.DauConfig;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * DAU 配置信息
 */
public interface DauConfigMapper extends BaseMapper<DauConfig> {
    List<DspDauConfig> selectDauConfig();

    List<DspDauProportionConfig> selectDauProportionConfig();

    /**
     * @param uniformPut 是否匀速投放0是1否
     */
    List<UniformPutDauConfig> selectUniformPut(@Param("uniformPut") Integer uniformPut);
}
