package com.dezhong.adx.admin.service.impl.account;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.config.GenerateKeyConfig;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.AddChannelInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetChannelUserReq;
import com.dezhong.adx.admin.controller.bean.req.slot.UpdateChannelReq;
import com.dezhong.adx.admin.controller.bean.res.account.ChannelNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelUserRes;
import com.dezhong.adx.admin.dao.entity.SysUserRole;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import com.dezhong.adx.admin.dao.mapper.SysUserRoleMapper;
import com.dezhong.adx.admin.dao.mapper.UserAccountMapper;
import com.dezhong.adx.admin.dao.mapper.UserChannelMapper;
import com.dezhong.adx.admin.service.helper.SendMail;
import com.dezhong.adx.admin.service.wrapper.account.UserChannelService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.CSVUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 渠道用户信息(UserChannel)表服务实现类
 *
 * @author cjf
 * @since 2021-04-19 11:55:10
 */
@Slf4j
@Service
public class UserChannelServiceImpl extends ServiceImpl<UserChannelMapper, UserChannel> implements UserChannelService {

    @Resource
    private UserChannelMapper mapper;

    @Resource
    private UserAccountMapper userAccountMapper;

    @Resource
    private SysUserRoleMapper sysUserRoleMapper;

    @Resource
    private SendMail sendEmail;

    @Override
    public List<ChannelNameRes> getChannelName(Integer channelType) {

        List<UserChannel> data;
        if (channelType != null && channelType == 1){
            data = mapper.selectList(new LambdaQueryWrapper<UserChannel>().ne(UserChannel::getChannelType, 2).orderByDesc(UserChannel::getOnTheOrder));
        }else if (channelType != null && channelType == 2){
            data = mapper.selectList(new LambdaQueryWrapper<UserChannel>().ne(UserChannel::getChannelType, 1).orderByDesc(UserChannel::getOnTheOrder));
        }else {
            data = mapper.selectList(new LambdaQueryWrapper<UserChannel>().orderByDesc(UserChannel::getOnTheOrder));
        }

        return BeanUtil.copyList(data, ChannelNameRes.class);
    }

    @Override
    public Page<GetChannelUserRes> getChannelList(GetChannelUserReq getChannelUserReq) {
        Page<GetChannelUserRes> page = getChannelUserReq.getPage(new Page<>(), "wuc.account_id");
        return page.setRecords(mapper.getChannelList(page, getChannelUserReq));
    }

    @Override
    public GetChannelUserRes getChannelInfo(Integer channelId) {
        return mapper.getChannelInfo(channelId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class) //如一表修改失败则回滚
    public void updateChannelInfo(UpdateChannelReq req) {
        UserChannel channel = BeanUtil.copyProperties(req, UserChannel.class);
        UserAccount userAccount = BeanUtil.copyProperties(req, UserAccount.class);
        userAccountMapper.updateById(userAccount);
        if (!StringUtils.hasText(channel.getImageUrl())) {
            channel.setImageUrl("");
        }
        mapper.updateById(channel);
    }

    @Override
    @Transactional(rollbackFor = Exception.class) //如一表添加失败则回滚
    public void addChannelInfo(AddChannelInfoReq req) {
        UserChannel channel = BeanUtil.copyProperties(req, UserChannel.class);
        UserAccount userAccount = BeanUtil.copyProperties(req, UserAccount.class);

        QueryWrapper<UserAccount> qw = new QueryWrapper<>();
        qw.eq("account", userAccount.getAccount());

        List<UserAccount> userAccountList = userAccountMapper.selectList(qw);
        try {
            //当注册的 的用户名 已存在时 报 用户存在异常
            if (userAccountList.size() > 0) {
                log.info("账号：{} 已存在.", userAccountList.get(0).getAccount());
                throw new ServiceException(SystemErrorEnum.ACCOUNT_IS_REPEAT);
            }else {
                if (!StringUtils.hasText(req.getEKey())){
                    req.setEKey(GenerateKeyConfig.generateKey());
                }

//                sendEmail.sendEmail(key , userAccount.getAccount() , userAccount.getPassword() , userAccount.getAccountName() , userAccount.getMailbox());

                //给类型添加默认值
                userAccount.setAccountType(1);

                //给密码加密！
                userAccount.setPassword(new BCryptPasswordEncoder().encode(req.getPassword()));

                if (userAccountMapper.insert(userAccount) >= 1) {
                    channel.setAccountId(userAccount.getAccountId());
                    channel.setChannelName(req.getChannelName());
                    channel.setEkey(req.getEKey());
                    if (!StringUtils.hasText(channel.getImageUrl())) {
                        channel.setImageUrl("");
                    }
                    mapper.insert(channel);

                    //添加完账号，给账号添加权限。默认普通账号 为2
                    SysUserRole sysUserRole = SysUserRole.builder()
                            .accountId(new Long(userAccount.getAccountId()))
                            .roleId(2L)
                            .build();
                    //执行添加账号权限
                    sysUserRoleMapper.insert(sysUserRole);

                }
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.ACCOUNT_IS_REPEAT);
        }
    }

    @Override
    public String downChannelList(GetChannelUserReq getChannelUserReq) {
        List<GetChannelUserRes> data = mapper.getChannelList(null, getChannelUserReq);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, GetChannelUserRes.class);
    }

}
