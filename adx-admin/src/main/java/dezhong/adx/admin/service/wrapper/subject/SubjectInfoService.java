package com.dezhong.adx.admin.service.wrapper.subject;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.subject.AddSubjectReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectListReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectMatDataReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpSubjectReq;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectListRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectMatDataRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectNameRes;
import com.dezhong.adx.admin.dao.entity.SubjectInfo;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * (SubjectInfo)表服务接口
 *
 * @author makejava
 * @since 2022-11-24 16:55:30
 */
public interface SubjectInfoService extends IService<SubjectInfo> {
    void updateChannelSubject(Integer subjectId);

    Boolean getChannelSubject();

    List<GetSubjectNameRes> getSubject(Integer subjectId);

    List<GetSubjectNameRes> getSlotMasterName();

    List<GetSubjectNameRes> getSlotChannelName();

    List<GetSubjectNameRes> getInvoicingSubject();

    Page<GetSubjectListRes> getSubjectList(GetSubjectListReq req);

    void downSubjectXlsx(GetSubjectListReq req, HttpServletResponse response);

    void addSubject(AddSubjectReq req);

    void updateSubject(UpSubjectReq req);

    void deleteSubject(Integer subjectId);

    Page<GetSubjectMatDataRes> getSubjectMatData(GetSubjectMatDataReq req);

    void downSubjectMatData(GetSubjectMatDataReq req, HttpServletResponse response);
}

