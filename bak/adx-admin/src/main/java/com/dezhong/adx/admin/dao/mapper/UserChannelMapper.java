package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.GetChannelUserReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelUserRes;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;

/**
 * 渠道用户信息(UserChannel)表数据库访问层
 *
 * @author cjf
 * @since 2021-04-19 11:55:09
 */
public interface UserChannelMapper extends BaseMapper<UserChannel> {
    /**
     * 获取渠道列表
     * @return
     */
    List<GetChannelUserRes> getChannelList(Page<GetChannelUserRes> page, @Param("getChannelUserReq")GetChannelUserReq getChannelUserReq);

    /**
     * 获取渠道单个信息
     */
    GetChannelUserRes getChannelInfo(@Param("channelId")Integer channelId);

    /**
     * 查询ID集合
     * @return
     */
    List<Integer> selectIdList();
}
