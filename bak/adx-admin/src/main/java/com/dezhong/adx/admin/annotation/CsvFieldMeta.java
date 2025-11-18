package com.dezhong.adx.admin.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * CSV 对象属性注解.
 *
 * @author by cjf on 2019/3/21.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CsvFieldMeta {


    /**
     * 是否必须
     */
    boolean required() default true;


}
