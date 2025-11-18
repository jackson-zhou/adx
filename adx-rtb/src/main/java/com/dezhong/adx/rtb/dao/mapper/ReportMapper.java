package com.dezhong.adx.rtb.dao.mapper;

import com.dezhong.adx.rtb.bean.ClkBehavior;
import com.dezhong.adx.rtb.bean.CounterUserInfo;
import com.dezhong.adx.rtb.bean.LogData;
import com.dezhong.adx.rtb.dao.entity.ReportRule;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ReportMapper {

    /**
     * 添加数据到宽表
     *
     * @param datas LogData
     */
    void addLogReport(@Param("list") List<LogData> datas);

    /**
     * 添加数据到后台展示
     *
     * @param datas LogData
     */
    void addBaseReport(@Param("list") List<LogData> datas, @Param("createTime") String createTime);
    /**
     * 添加用户数据
     *
     * @param reqData data
     */
    void addUserInfo(@Param("data") List<CounterUserInfo> reqData, @Param("date") String date);

    /**
     * 获取用户某天数据
     *
     * @param date 日期
     * @return 次数
     */
    Integer getUserInfoCount(@Param("date") String date,@Param("os")Integer os);

    /**
     * 获取用户数据
     * @param date 日期
     * @param current 当前页
     * @return CounterUserInfo
     */
    List<CounterUserInfo> getUserInfoList(@Param("date") String date,@Param("os")Integer os, @Param("current") Integer current);

    /**
     * 渠道广告位真实请求数统计。
     *
     * @param reqData
     */
    void addChannelRealResReport(@Param("list") List<LogData> reqData);

    /**
     * 新增点击日志
     *
     * @param datas datas
     */
    void addClkReport(List<LogData> datas);

    /**
     * 新增点击宏坐标
     *
     * @param datas datas
     */
    void addClkBehavior(@Param("list") List<ClkBehavior> datas);

    /**
     * 添加10个参数校验
     *
     * @param reportRules List<ReportRule>
     */
    void addReportRule(@Param("list") List<ReportRule> reportRules);


}
