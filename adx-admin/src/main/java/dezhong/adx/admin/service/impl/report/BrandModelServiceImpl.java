package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.report.GetBrandModelListRes;
import com.dezhong.adx.admin.dao.entity.BrandModel;
import com.dezhong.adx.admin.dao.mapper.BrandModelMapper;
import com.dezhong.adx.admin.service.wrapper.report.BrandModelService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 设备品牌表(BrandModel)表服务实现类
 *
 * @author Szl
 * @since 2021-10-28 17:00:41
 */
@Service
public class BrandModelServiceImpl extends ServiceImpl<BrandModelMapper, BrandModel> implements BrandModelService {

    @Resource
    private BrandModelMapper brandModelMapper;

    /**
     * 获取设备信息
     *
     * @return GetBrandModelListRes
     */
    @Override
    public List<GetBrandModelListRes> getBrandModelList() {
        try {
            QueryWrapper<BrandModel> qw = new QueryWrapper<>();     //创建条件构造器
            qw.eq("p_id",0);    //设置条件  只要父id位0 他就是父设备  所以我们要查出父设备信息
            List<GetBrandModelListRes> list = new ArrayList<>();    //创建 GetBrandModelListRes 对像 集合


            for (BrandModel bm : brandModelMapper.selectList(qw)){      //遍历查询出来的结果集
                GetBrandModelListRes getBrandModelListRes = new GetBrandModelListRes(); //遍历一次创建一个对象
                getBrandModelListRes.setId(bm.getId()); //设置我们只要的结果就好
                getBrandModelListRes.setName(bm.getName());
                list.add(getBrandModelListRes); //添加至集合中
            }
            return BeanUtil.copyList(list , GetBrandModelListRes.class);        //转型返回
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_BRAND_MODEL_LIST,e);  //捕获异常
        }
    }
}

