package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.account.permission.ListReq;
import com.dezhong.adx.admin.controller.bean.res.account.permission.AdminCountListRes;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 账号表(WebUserAccount)表数据库访问层
 *
 * @author cjf
 * @since 2021-04-18 21:23:39
 */
public interface UserAccountMapper extends BaseMapper<UserAccount> {
    List<AdminCountListRes> selectAdminList(Page<AdminCountListRes> page, @Param("req") ListReq req);
}
