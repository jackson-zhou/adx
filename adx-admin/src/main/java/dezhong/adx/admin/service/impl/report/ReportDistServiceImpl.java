package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.dao.mapper.ReportDistMapper;
import com.dezhong.adx.admin.dao.entity.ReportDist;
import com.dezhong.adx.admin.service.wrapper.report.ReportDistService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 应用分发后台报表信息(ReportDist)表服务实现类
 *
 * @author Szl
 * @since 2022-01-17 11:19:50
 */
@Service
public class ReportDistServiceImpl extends ServiceImpl<ReportDistMapper, ReportDist> implements ReportDistService {

    @Resource
    private ReportDistMapper reportDistMapper;

    /**
     * 聚合 Dist 表中的数据
     * @param groupTime String
     * @param mark int
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void groupReportDist(String groupTime, Integer mark) {
        List<ReportDist> reportDists = reportDistMapper.groupReportDist(groupTime, mark);
        if (CollectionUtil.isNotEmpty(reportDists)){
            LambdaUpdateWrapper<ReportDist> lq = Wrappers.lambdaUpdate();
            remove(lq.eq(ReportDist::getMark, mark).le(ReportDist::getTimeHour, groupTime));
            saveBatch(reportDists);
        }
    }

    @Override
    @Transactional
    public void groupReportDistMinute(String groupTime, Integer mark) {
        // 更新指定时间前未合并的数据标记为2            未合并数据为 0    将要被合并 2      合并后 1
        QueryWrapper<ReportDist> qw = new QueryWrapper<>();
        qw.eq("mark", mark);
        qw.eq("time_hour", groupTime);
        getBaseMapper().update(ReportDist.builder().mark(2).build(), qw);

        // 查询指定时间前零散数据合并结果。
        List<ReportDist> reportDists = getBaseMapper().groupReportDistMinute(groupTime, 2);

        // 删除最新一个小时的零散数据数据。
        QueryWrapper<ReportDist> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("mark",2);
        queryWrapper.eq("time_hour", groupTime);
        remove(queryWrapper);
        // 保存合并结果。
        saveBatch(reportDists);
    }
}

