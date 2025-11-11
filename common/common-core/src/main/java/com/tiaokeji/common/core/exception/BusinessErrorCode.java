package com.tiaokeji.common.core.exception;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum BusinessErrorCode implements ErrorCode {


    /**
     * 客户端错误
     */
    BAD_REQUEST(400, "Illegal requests"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "没有该操作权限"),
    NOT_FOUND(404, "请求未找到"),
    METHOD_NOT_ALLOWED(405, "请求方法不正确"),
    LOCKED(423, "请求失败，请稍后重试"),
    TOO_MANY_REQUESTS(429, "请求过于频繁，请稍后重试"),


    /**
     * 服务端错误
     */
    INTERNAL_SERVER_ERROR(500, "系统异常"),
    NOT_IMPLEMENTED(501, "功能未实现/未开启"),
    ERROR_CONFIGURATION(502, "错误的配置项"),



    /**
     * 其他错误
     */
    UNKNOWN_ERROR(999999, "未知错误");


    private final Integer code;
    private final String message;

}