package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectCollectReq;
import com.dezhong.adx.admin.controller.bean.res.subject.DownSubjectCollectRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectCollectRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectListRes;
import com.dezhong.adx.admin.dao.entity.SubjectCollect;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 主体汇总报表(SubjectCollect)表数据库访问层
 *
 * @author szl
 * @since 2023-07-24 14:03:37
 */
public interface SubjectCollectMapper extends BaseMapper<SubjectCollect> {
    List<SubjectCollect> subjectCollectMerge(@Param("time") String time);

    List<GetSubjectCollectRes> getSubjectCollect(@Param("page") Page<GetSubjectCollectRes> page, @Param("req") GetSubjectCollectReq req);

    List<DownSubjectCollectRes> downSubjectCollectRes(@Param("page") Page<DownSubjectCollectRes> page, @Param("req") GetSubjectCollectReq req);

}

