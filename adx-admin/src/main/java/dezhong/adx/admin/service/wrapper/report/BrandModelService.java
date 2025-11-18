package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.res.report.GetBrandModelListRes;
import com.dezhong.adx.admin.dao.entity.BrandModel;

import java.util.List;

/**
 * 设备品牌表(BrandModel)表服务接口
 *
 * @author Szl
 * @since 2021-10-28 17:00:41
 */
public interface BrandModelService extends IService<BrandModel> {
    /**
     * 获取设备信息
     *
     * @return GetBrandModelListRes
     */
    List<GetBrandModelListRes> getBrandModelList();
}

