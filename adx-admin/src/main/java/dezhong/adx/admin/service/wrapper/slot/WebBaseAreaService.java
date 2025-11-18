package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.res.tree.TreeResponse;
import com.dezhong.adx.admin.dao.entity.WebBaseArea;

import java.util.List;

/**
 * 基础城市表(WebBaseArea)
 *
 * @author makejava
 * @since 2022-05-31 16:44:46
 */
public interface WebBaseAreaService extends IService<WebBaseArea> {
    /**
     * 获取所有省份信息列表(包括直辖市)
     * @return 返回省份信息列表
     */
    List<TreeResponse> getProv();

    /**
     * 根据省份编码获取城市列表
     * @param cityCode 省份编码
     * @return 城市信息列表
     */
    List<WebBaseArea> getCity(Integer cityCode);
}

