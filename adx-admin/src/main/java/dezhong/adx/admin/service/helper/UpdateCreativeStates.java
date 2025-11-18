package com.dezhong.adx.admin.service.helper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dezhong.adx.admin.dao.entity.Creative;
import com.dezhong.adx.admin.dao.entity.CreativeVerify;
import com.dezhong.adx.admin.dao.mapper.CreativeMapper;
import com.dezhong.adx.admin.dao.mapper.CreativeVerifyMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author Created by Szl on
 * @date 2021/11/9 11:16
 */
@Slf4j
@Component
public class UpdateCreativeStates {
    @Resource
    CreativeMapper creativeMapper;

    @Resource
    CreativeVerifyMapper creativeVerifyMapper;

    public void updateVerifyInfo(Integer creativeId){
        //定义 未审核变量
        int unreviewed = 0;
        //定义 已通过变量
        int passed = 0;
        //定义 未通过变量
        int notPass = 0;
        //审核状态 - 0-未审核 1-已通过 2-未通过 3-部分通过 4-部分拒绝
        int number = 0;
        QueryWrapper<CreativeVerify> qw = new QueryWrapper<>();

        //每次添加完成后，将本次被审核的创意编号 写给 条件构造器
        qw.eq("creative_id" , creativeId);
        //根据条件构造器中 寻找对应数据
        List<CreativeVerify> creativeVerifyList =  creativeVerifyMapper.selectList(qw);

        //开始遍历
        for (CreativeVerify cvl : creativeVerifyList){
            //将 数据 某个计划的 所有审核状态 进行投票  0 = 未通过
            if(cvl.getChannelVerifyStatus().equals(0)){
                unreviewed++;
                //1 = 已通过
            }else if(cvl.getChannelVerifyStatus().equals(1)){
                passed++;
                //2 = 未通过
            }else if (cvl.getChannelVerifyStatus().equals(2)){
                notPass++;
            }
        }


        //Finally 默认为全部未审核，如果 三种情况都存在则 设置为 部分通过
        if(passed != 0 && unreviewed != 0 && notPass !=0){
            number = 3;
            //如果 未通过是全部，并且未审核和已审核都为0的情况下  就是 全部未通过 2-未通过
        }else if(notPass > 0 && unreviewed == 0 && passed == 0){
            number = 2;
            //如果 全部都通过 ， 并且未审核和未通过都为0的情况下  就是 全部已通过 1-已通过
        }else if(passed > 0 && unreviewed == 0 && notPass == 0){
            number = 1;
            //如果 部分通过 并且 部分未通过 则 显示 部分未通过 4-部分未通过
        }else if(passed > 0 && notPass > 0){
            number = 4;
            //如果 部分通过 并且 部分 未审核 则 显示 部分 通过 3-部分通过
        }else if (passed > 0 && unreviewed > 0){
            number = 3;
            //如果 部分未通过 并且 部分未审核 则 显示 部分未通过 4-部分未通过
        }else if(notPass > 0 && unreviewed > 0){
            number = 4;
        }

        //设置 Creative 实体中的 审核属性
        Creative creative = Creative.builder()
                .creativeId(creativeId)
                .cert(number)
                .build();

        //根据 创意编号 执行修改
        creativeMapper.updateById(creative);
    }
}
