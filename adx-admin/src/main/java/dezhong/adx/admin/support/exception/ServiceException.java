package com.dezhong.adx.admin.support.exception;


import com.dezhong.adx.admin.constant.enums.error.ErrorCode;

/**
 * 服务（业务）异常
 *
 * @author by cjf on 2021/4/18.
 */
public class ServiceException extends RuntimeException {


    private static final long serialVersionUID = -700673468080294922L;
    private ErrorCode errorCode;

    public ErrorCode getErrorCode() {
        return errorCode;
    }

    public ServiceException(Throwable cause) {
        super(cause);
    }

    public ServiceException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    public ServiceException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public ServiceException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public ServiceException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public ServiceException(String message) {
        super(message);
    }

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}

