package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.controller.bean.res.tree.TreeResponse;
import com.dezhong.adx.admin.dao.entity.WebBaseArea;

import java.util.List;

/**
 * 基础城市表(DspBaseArea)
 *
 * @author makejava
 * @since 2022-05-31 16:44:46
 */
public interface WebBaseAreaMapper extends BaseMapper<WebBaseArea> {

    /**
     * 查询树形结构的城市列表
     * @return
     */
    List<TreeResponse> selectBaseAreaList();
}

