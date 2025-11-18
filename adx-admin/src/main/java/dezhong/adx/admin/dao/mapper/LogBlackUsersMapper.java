package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.dao.entity.LogBlackUsers;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * (LogBlackUsers)表数据库访问层
 *
 * @author cjf
 * @since 2022-03-06 22:36:08
 */
public interface LogBlackUsersMapper extends BaseMapper<LogBlackUsers> {

    @Insert("INSERT INTO log_black_users SELECT date_res, ip, 3 FROM ( SELECT date_res, ip FROM log_bid_temp WHERE uni_show_smt = 1 GROUP BY LEFT ( time_key_req, 12 ), ip HAVING count( 1 ) > 6 ) AS da GROUP BY ip")
    void addBlackIp();

    @Insert("INSERT into log_black_users SELECT date_res,user_id,1 FROM ( SELECT date_res,user_id FROM log_bid_temp where uni_show_smt = 1 GROUP BY left(time_key_req,12),app_bundle,user_id HAVING count(1) > 4 )as a GROUP BY user_id")
    void addBlackUser();

    @Select("SELECT user_id FROM log_bid where date_res = #{day} and dpsu_smt = 1 and dsp_id = 2001")
    List<String> loadDidiDpUser(@Param("day") String day);

    @Insert("INSERT into log_black_users SELECT date_res,user_id,4 FROM( SELECT date_res, user_id FROM log_bid_temp WHERE ip != rep_ip GROUP BY user_id )  AS da")
    void addBalckUserIpIncon();
}

