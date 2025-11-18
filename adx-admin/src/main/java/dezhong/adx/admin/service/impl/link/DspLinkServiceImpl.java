package com.dezhong.adx.admin.service.impl.link;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.Constants;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.controller.bean.req.link.AddDspLinkReq;
import com.dezhong.adx.admin.controller.bean.req.link.GetDspLinkInfoReq;
import com.dezhong.adx.admin.controller.bean.req.link.UpdateDspLinkReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkRes;
import com.dezhong.adx.admin.dao.entity.DspLink;
import com.dezhong.adx.admin.dao.mapper.DspLinkMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.link.DspLinkService;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2024/04/22.
 */
@Slf4j
@Service
public class DspLinkServiceImpl extends ServiceImpl<DspLinkMapper, DspLink> implements DspLinkService {


    @Resource
    private TokenService tokenService;
    @Resource
    private StringRedisTemplate redis;

    @Override
    public void addLink(AddDspLinkReq addLinkReq) {
        log.info("addLink info:{}", JSON.toJSONString(addLinkReq));
        DspLink dspLink = BeanUtil.copyProperties(addLinkReq, DspLink.class);
        save(dspLink);
        redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
    }

    @Override
    public void updateLink(UpdateDspLinkReq updateLinkReq) {
        log.info("updateLink info:{}", JSON.toJSONString(updateLinkReq));
        DspLink dspLink = BeanUtil.copyProperties(updateLinkReq, DspLink.class);
        updateById(dspLink);
        redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
    }

    @Override
    public Page<GetDspLinkRes> getLinkList(GetDspLinkInfoReq req) {
        Page<GetDspLinkRes> page = req.getPage(new Page<>(), "link_id");
        return page.setRecords(getBaseMapper().getLinkList(page, req));
    }

    @Override
    public List<GetDspLinkNameRes> getLinkName(Integer dspId) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (2 == loginRes.getUser().getAccountType()) {
            dspId = tokenService.getAccountTypeId();
        }
        List<DspLink> data = getBaseMapper()
                .selectList(new LambdaQueryWrapper<DspLink>()
                        .eq(dspId != null, DspLink::getDspId, dspId)
                        .eq(DspLink::getIsDelete, Constants.NO_DELETE_STATUS)
                        .orderByDesc(DspLink::getLinkId));
        return BeanUtil.copyList(data, GetDspLinkNameRes.class);
    }

    @Override
    public void deleteLink(Integer linkId) {
        log.info("deleteLink req:{}", linkId);
        getBaseMapper().updateById(DspLink.builder().linkId(linkId)
                .isDelete(Constants.DELETE_STATUS).build());
        redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
    }
}
