package com.dezhong.adx.admin.support.exception;

import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.support.R;
import org.apache.catalina.connector.ClientAbortException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Set;


/**
 * 统一异常处理
 *
 * @author by cjf on 2021/4/18.
 */
@RestControllerAdvice(value = "com.dezhong.adx")
public class GlobalExceptionHandler {

    private final Logger log = LoggerFactory.getLogger("error");

    /**
     * 服务异常处理
     *
     * @param ex ServiceException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = ServiceException.class)
    public R<Object> handleServiceException(ServiceException ex) {
        log.error(ex.getMessage(), ex);
        if (ObjectUtils.isEmpty(ex.getErrorCode()) && !StringUtils.hasText(ex.getMessage())) {
            return R.failed(SystemErrorEnum.FAIL);
        } else {
            return R.failed(ex.getErrorCode(), ex.getMessage());
        }
    }

    /**
     * 系统异常出来
     *
     * @param request HttpServletRequest
     * @param ex      Exception
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = Exception.class)
    public R<Object> handleException(HttpServletRequest request, Exception ex) {
        R<Object> result;
        if (ex instanceof NoHandlerFoundException) {
            result = R.failed(SystemErrorEnum.NOT_FOUND.getCode(), "接口 [" + request.getRequestURI() + "] 不存在");
        } else {
            result = R.failed(SystemErrorEnum.INTERNAL_SERVER_ERROR.getCode(), "接口 [" + request.getRequestURI() + "] 内部错误，请联系管理员");
        }
        log.error(result.getMsg(), ex);
        return result;
    }


    /**
     * MediaType 类型错误
     *
     * @param ex HttpMediaTypeNotSupportedException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = HttpMediaTypeNotSupportedException.class)
    public R<Object> handleHttpMediaTypeNotSupportedException(Exception ex) {
        log.error(ex.getMessage(), ex);
        return R.failed(SystemErrorEnum.CONTENT_TYPE_TYPE);
    }

    /**
     * 握手返回给客户端时，客户端已经关闭,则不需要返回数据给客户端
     */
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    @ExceptionHandler(value = ClientAbortException.class)
    public R<Object> handleClientAbortException(ClientAbortException ex) {
        log.error(ex.getMessage(), ex);
        //socket is closed, cannot return any response
        return null;
    }


    /**
     * 参数校验异常
     *
     * @param ex ConstraintViolationException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = ConstraintViolationException.class)
    public R<Object> handleConstraintViolationException(ConstraintViolationException ex) {
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();
        ConstraintViolation<?> violation = violations.iterator().next();
        String message = violation.getMessage();
        return R.failed(SystemErrorEnum.LACK_PARAM.getCode(), message);
    }

    /**
     * 对象参数校验异常
     *
     * @param ex MethodArgumentNotValidException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public R<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        BindingResult bindingResult = ex.getBindingResult();
        StringBuilder errorMesssage = new StringBuilder();

        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            errorMesssage.append(fieldError.getDefaultMessage()).append(", ");
        }
        return R.failed(SystemErrorEnum.LACK_PARAM.getCode(), errorMesssage.toString());
    }


    /**
     * 参数校验异常
     *
     * @param ex BindException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(BindException.class)
    public R<Object> handleBindException(BindException ex) {
        BindingResult result = ex.getBindingResult();
        FieldError error = result.getFieldError();
        String field = error.getField();
        String code = error.getDefaultMessage();
        String message = String.format("%s:%s", field, code);
        return R.failed(SystemErrorEnum.LACK_PARAM.getCode(), message);
    }


    /**
     * JSON 转化异常
     *
     * @param e HttpMessageNotReadableException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R<Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        return R.failed(SystemErrorEnum.JSON_FORMAT.getCode(), "JSON 转化失败: " + e.getMessage());
    }

    /**
     * 对象参数校验异常
     *
     * @param ex MethodArgumentTypeMismatchException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
    public R<Object> handleMethodArgumentNotValidException(MethodArgumentTypeMismatchException ex) {
        String errorMesssage = "参数 " + ex.getName() + " 类型错误";
        return R.failed(SystemErrorEnum.PARAM_TYPE.getCode(), errorMesssage);
    }

    /**
     * 缺少参数异常
     *
     * @param ex MissingServletRequestParameterException
     * @return 错误码和自定义错误信息
     */
    @ExceptionHandler(value = MissingServletRequestParameterException.class)
    public R<Object> handleMissingServletRequestParameterException(MissingServletRequestParameterException ex) {
        String errorMesssage = "缺少参数 " + ex.getParameterName();
        return R.failed(SystemErrorEnum.LACK_PARAM.getCode(), errorMesssage);
    }


}
