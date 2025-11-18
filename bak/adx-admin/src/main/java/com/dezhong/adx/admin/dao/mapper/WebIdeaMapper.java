package com.dezhong.adx.admin.dao.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.idea.GetIdeaListReq;
import com.dezhong.adx.admin.controller.bean.res.idea.DownIdeaListRes;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaListRes;
import com.dezhong.adx.admin.dao.entity.WebIdea;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 * @author makejava
 * @since 2022-05-26 19:05:35
 */
public interface WebIdeaMapper extends BaseMapper<WebIdea> {


    List<GetIdeaListRes> getIdeaList(Page<GetIdeaListRes> page, @Param("req") GetIdeaListReq req);

    List<DownIdeaListRes> downIdeaList(Page<DownIdeaListRes> page, GetIdeaListReq req);
}

