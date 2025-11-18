package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDauDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDauListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneDauConfigRes;
import com.dezhong.adx.admin.dao.entity.WebDauConfig;

import java.util.List;

/**
 * (WebDauConfig)
 *
 * @author makejava
 * @since 2022-12-01 18:51:12
 */
public interface WebDauConfigService extends IService<WebDauConfig> {

    /**
     * 获取DAU配置列表。 默认查询当天。
     * @param req
     * @return
     */
    Page<GetDauListRes> getDauList(GetDauListReq req);

    /**
     * 添加DAU配置信息。
     * @param req
     */
    void addDauConfig(AddDauConfigReq req);

    /**
     * 修改DAU配置信息
     * @param req
     */
    void updateDauConfig(UpdateDauConfigReq req);

    /**
     * 获取单个的DAU配置信息
     * @param req
     * @return
     */
    GetOneDauConfigRes getOneDauConfig(GetOneDauConfigReq req);

    /**
     * 获取某个DAU配置的详情
     * @param reportReq
     * @return
     */
    List<GetDauDetailListRes> getDauDetailList(GetDauDetailListReq reportReq);

    /**
     * 禁用某个DAU配置
     * @param req DisableDauConfigReq
     */
    void disableDauConfig(DisableDauConfigReq req);

    /**
     * 是否启动DAU匀速投放
     * @param req DisableDauConfigReq
     */
    void updateDauUniformPutStatus(DisableDauUniformPutConfigReq req);

    /**
     * 是否无视qps配置
     * @param req DisableDauIgnoreQpsConfigReq
     */
    void updateIgnoreQpsStatus(DisableDauIgnoreQpsConfigReq req);
}

