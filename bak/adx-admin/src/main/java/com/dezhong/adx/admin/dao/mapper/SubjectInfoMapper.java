package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectListReq;
import com.dezhong.adx.admin.controller.bean.res.subject.DownSubjectListRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectListRes;
import com.dezhong.adx.admin.dao.entity.SubjectInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (SubjectInfo)表数据库访问层
 *
 * @author makejava
 * @since 2022-11-24 16:55:30
 */
public interface SubjectInfoMapper extends BaseMapper<SubjectInfo> {
    List<GetSubjectListRes> getSubjectList(@Param("page") Page<GetSubjectListRes> page, @Param("req") GetSubjectListReq req, @Param("channelId") Integer channelId);
    List<DownSubjectListRes> downSubjectXlsx(@Param("page") Page<DownSubjectListRes> page, @Param("req") GetSubjectListReq req, @Param("channelId") Integer channelId);
    void channelSubjectUpdate(@Param("subjectId") Integer subjectId, @Param("channelId") Integer channelId);


}

