package com.dezhong.adx.admin.service.wrapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectCollectReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpdateDspSubjectFormerNameReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpdateDspSubjectReq;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectCollectRes;
import com.dezhong.adx.admin.dao.entity.SubjectCollect;

import jakarta.servlet.http.HttpServletResponse;

/**
 * 主体汇总报表(SubjectCollect)表服务接口
 *
 * @author szl
 * @since 2023-07-24 14:03:38
 */
public interface SubjectCollectService extends IService<SubjectCollect> {
    void subjectCollectMerge();

    Page<GetSubjectCollectRes> getSubjectCollect(GetSubjectCollectReq req);

    void updateDspSubject(UpdateDspSubjectReq req);

    void downSubjectCollectXlsx(GetSubjectCollectReq req, HttpServletResponse response);

    void getDspSubjectFormerNameReq(UpdateDspSubjectFormerNameReq req);
}

