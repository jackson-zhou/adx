package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.rtb.dao.entity.TaobaoMaterial;
import com.dezhong.adx.rtb.dao.mapper.TaobaoMaterialMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.TaobaoMaterialIndex;
import com.dezhong.adx.rtb.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/08/24.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class TaobaoMaterialParser extends Parser {

    @Resource
    private TaobaoMaterialIndex taobaoMaterialIndex;
    @Resource
    private TaobaoMaterialMapper taobaoMaterialMapper;

    @Override
    public void initParser() {
        log.info("initTaobaoMateria start");
        taobaoMaterialIndex.clear();
        String today = DateUtil.today();
        List<TaobaoMaterial> taobaoMaterials = taobaoMaterialMapper.selectList(
                new LambdaQueryWrapper<TaobaoMaterial>()
                        .le(TaobaoMaterial::getStartTime, today)
                        .ge(TaobaoMaterial::getEndTime, today));
        if (CollectionUtil.isNotEmpty(taobaoMaterials)) {
            taobaoMaterials.forEach(material -> taobaoMaterialIndex.add(material.getTaskId()+"_"+material.getDspSlotId(), material));
        }
        log.info("initTaobaoMateria end");
    }
}
