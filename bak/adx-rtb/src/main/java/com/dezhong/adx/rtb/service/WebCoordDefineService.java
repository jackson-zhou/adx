package com.dezhong.adx.rtb.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.rtb.dao.entity.WebCoordDefine;


/**
 * 记录点击请求链接坐标信息宏替换的次数(WebCoordDefine)
 *
 * @author szl
 * @since 2022-06-16 16:37:27
 */
public interface WebCoordDefineService extends IService<WebCoordDefine> {
    /**
     * 获取一次rtb添加在redis中的宏替换数据
     */
    void getMacroSubstitution();
}

