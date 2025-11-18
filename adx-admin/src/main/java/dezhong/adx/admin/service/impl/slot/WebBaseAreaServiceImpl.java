package com.dezhong.adx.admin.service.impl.slot;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.res.tree.TreeResponse;
import com.dezhong.adx.admin.dao.entity.WebBaseArea;
import com.dezhong.adx.admin.dao.mapper.WebBaseAreaMapper;
import com.dezhong.adx.admin.service.wrapper.slot.WebBaseAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 基础城市表(WebBaseArea)
 *
 * @author makejava
 * @since 2022-05-31 16:44:46
 */
@Service
public class WebBaseAreaServiceImpl extends ServiceImpl<WebBaseAreaMapper, WebBaseArea> implements WebBaseAreaService {

    @Resource
    private WebBaseAreaMapper webBaseAreaMapper;

    @Override
    public List<TreeResponse> getProv() {
        return webBaseAreaMapper.selectBaseAreaList();
    }

    @Override
    public List<WebBaseArea> getCity(Integer cityCode) {
        QueryWrapper<WebBaseArea> wrapper = new QueryWrapper<>();
        wrapper.eq("parent_id",cityCode);
        return list(wrapper);
    }
}

