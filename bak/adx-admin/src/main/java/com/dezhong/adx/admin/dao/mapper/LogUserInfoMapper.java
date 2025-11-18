package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.dao.entity.LogUserInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface LogUserInfoMapper extends BaseMapper<LogUserInfo> {

    int getBiaduUserInfoCount(@Param("date") String date);

    List<LogUserInfo> getBiaduUserInfo(@Param("date") String date,@Param("startPage")int startPage, @Param("endPage")int endPage);
}
