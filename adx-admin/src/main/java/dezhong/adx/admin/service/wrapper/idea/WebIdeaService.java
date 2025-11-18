package com.dezhong.adx.admin.service.wrapper.idea;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.idea.AddIdeaReq;
import com.dezhong.adx.admin.controller.bean.req.idea.GetIdeaListReq;
import com.dezhong.adx.admin.controller.bean.req.idea.IdeaStatusReq;
import com.dezhong.adx.admin.controller.bean.req.idea.ReviseIdeaReq;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaListRes;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaOneRes;
import com.dezhong.adx.admin.dao.entity.WebIdea;

import jakarta.servlet.http.HttpServletResponse;

/**
 * @author makejava
 * @since 2022-05-26 19:03:48
 */
public interface WebIdeaService extends IService<WebIdea> {

    /**
     * 添加创意
     * @param req
     */
    void addIdea(AddIdeaReq req);

    /**
     * 获取创意列表
     * @param req
     * @return
     */
    Page<GetIdeaListRes> getIdeaList(GetIdeaListReq req);

    /**
     * 修改创意状态 1 启用  2 禁用  3 删除
     * @param req
     */
    void reviseIdeaState(IdeaStatusReq req);

    /**
     * 修改创意
     * @param req
     */
    void reviseIdea(ReviseIdeaReq req);

    /**
     * 下载创意列表
     * @param response
     * @param req
     */
    void downIdeaList(HttpServletResponse response, GetIdeaListReq req);

    /**
     * 根据ID获取某个广告创意
     * @param ideaId
     * @return
     */
    GetIdeaOneRes getByIdOne(Integer ideaId);
}

