package com.dezhong.adx.admin.support;

import org.slf4j.MDC;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.UUID;


/**
 * 添加日志唯一 ID
 *
 * @author by cjf on 2019/6/22.
 */
public class ControllerInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        //在请求处理之前进行调用（Controller方法调用之前）
        MDC.put("requestId", UUID.randomUUID().toString().replace("-", ""));
        // 只有返回true才会继续向下执行，返回false取消当前请求
        return true;
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        //在整个请求结束之后被调用
        MDC.clear();
    }


}
