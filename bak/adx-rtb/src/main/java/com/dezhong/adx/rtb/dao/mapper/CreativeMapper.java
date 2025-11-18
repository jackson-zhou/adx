package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.index.CreativeDelivery;
import com.dezhong.adx.rtb.dao.entity.Creative;

import java.util.List;

/**
 * 创意信息表(Creative)表数据库访问层
 *
 * @author makejava
 * @since 2021-10-16 15:27:57
 */
public interface CreativeMapper extends BaseMapper<Creative> {

    List<CreativeDelivery> selectCreativeDelivery();
}

