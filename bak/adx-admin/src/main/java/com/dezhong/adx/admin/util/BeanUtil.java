package com.dezhong.adx.admin.util;


import com.alibaba.druid.util.StringUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.support.exception.ServiceException;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 实体转换
 *
 * @author chenjianfan
 * 2017/9/27 14:59
 */
public class BeanUtil {

    /**
     * 比较两个对象不同内容，并且修改目标对象内容
     *
     * @param destObject 目标对象
     * @param srcObjcet  源对象
     * @return (UserAddress.class, us, updateAddressRequest))
     */
    public static <T> T modifyContent(Object destObject, Object srcObjcet, Class<T> destClazz) {

        if (null == destObject || null == srcObjcet) {
            if (destObject == null && srcObjcet == null) {
                return null;
            } else if (srcObjcet == null) {
                return (T) destObject;
            } else {
                return JSON.parseObject(JSON.toJSONString(srcObjcet), destClazz);
            }
        }

        JSONObject destMap = JSON.parseObject(JSON.toJSONString(destObject));
        JSONObject srcMap = JSON.parseObject(JSON.toJSONString(srcObjcet));

        for (String key : srcMap.keySet()) {
            destMap.put(key, srcMap.get(key));
        }

        return JSON.parseObject(destMap.toJSONString(), destClazz);
    }


    /**
     * 对象转换
     *
     * @param destClazz 目标对象
     * @param srcObject 对象
     * @param <T>       实体
     * @param <E>       实体
     * @return 转换后的实体
     */
    public static <E, T> T copyProperties(E srcObject, Class<T> destClazz) {
        try {
            if (null == srcObject) {
                return destClazz.newInstance();
            } else {
                String strObj = JSON.toJSONString(srcObject);
                return JSON.parseObject(strObj, destClazz);
            }
        } catch (InstantiationException | IllegalAccessException e) {
            throw new ServiceException(SystemErrorEnum.OBJECT_COPY, e);
        }
    }

    public static <T> List<T> copyList(String target, Class<T> destClazz) {

        if (StringUtils.isEmpty(target)) {
            return new ArrayList<>();
        }

        return JSON.parseArray(target, destClazz);

    }

    /**
     * 集合转换
     *
     * @param source           数据集
     * @param destinationClass 转换类型
     * @param <E>              类型
     * @return 转换对象集合
     */
    public static <E> List<E> copyList(List<?> source, Class<E> destinationClass) {
        if (CollectionUtils.isEmpty(source)) {
            return Collections.emptyList();
        } else {
            String content = JSON.toJSONString(source);
            return JSON.parseArray(content, destinationClass);

        }
    }

    /**
     * 将 MyBatis Plus 的 Page 对象转换为指定类型的 Page 对象
     *
     * @param page             MyBatis Plus 的 Page 对象
     * @param destinationClass 转换类型
     * @param <E>              类型
     * @return 转换后的 Page 对象
     */
    public static <E> Page<E> convertPage(Page<?> page, Class<E> destinationClass) {
        if (page == null || page.getRecords().isEmpty()) {
            return new Page<>(page.getCurrent(), page.getSize());
        } else {
            String content = JSON.toJSONString(page.getRecords());
            List<E> records = JSON.parseArray(content, destinationClass);
            Page<E> convertedPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
            convertedPage.setRecords(records);
            return convertedPage;
        }
    }

    /**
     * 对象转换json对象
     *
     * @param srcObject 源对象
     * @return Object
     */
    public static Object convertToJson(Object srcObject) {
        try {
            if (null == srcObject) {
                return null;
            } else {
                return JSON.toJSONString(srcObject);
            }
        } catch (Exception e) {
            return null;
        }

    }
}
