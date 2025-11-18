package com.dezhong.adx.admin.service.wrapper.account;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.AddChannelInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetChannelUserReq;
import com.dezhong.adx.admin.controller.bean.req.slot.UpdateChannelReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelUserRes;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import com.dezhong.adx.admin.controller.bean.res.account.ChannelNameRes;

import java.util.List;

/**
 * 渠道用户信息(UserChannel)表服务接口
 *
 * @author cjf
 * @since 2021-04-19 11:55:10
 */
public interface UserChannelService extends IService<UserChannel> {

    /**
     * 查询渠道id和名称
     *
     * @param channelType 渠道类型
     * @return id和名称
     */
    List<ChannelNameRes> getChannelName(Integer channelType);

    /**
     * 获取渠道列表
     * @param getChannelUserReq
     * @return
     */
    Page<GetChannelUserRes> getChannelList(GetChannelUserReq getChannelUserReq);

    /**
     * 获取渠道单个信息
     */
    GetChannelUserRes getChannelInfo(Integer channelId);

    /**
     * 修改渠道信息
     * @param req
     * @return
     */
    void updateChannelInfo(UpdateChannelReq req);

    /**
     * 删除单/多个渠道与账号信息
     * @param req
     * @return
     */
//    Integer deleteChannelInfo(DeleteChannelReq req);

    /**
     * 添加渠道信息
     */
    void addChannelInfo(AddChannelInfoReq addChannelInfoReq);

    /**
     * 下载渠道管理表
     */
    String downChannelList(GetChannelUserReq getChannelUserReq);
}
