package com.tiaokeji.common.web.wrapper;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.core.exception.ErrorCode;
import com.tiaokeji.common.json.util.JsonUtils;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(Integer code, String msg, T data) {


    // 默认成功状态码
    private static final int SUCCESS_CODE = 200;
    private static final String SUCCESS_MSG = "success";

    // 成功响应，带数据
    public static <T> ApiResponse<T> success(String msg) {
        return new ApiResponse<>(SUCCESS_CODE, SUCCESS_MSG, null);
    }


    // 成功响应，带数据
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(SUCCESS_CODE, SUCCESS_MSG, data);
    }

    // 成功响应，不带数据
    public static <T> ApiResponse<Void> success() {
        return new ApiResponse<>(SUCCESS_CODE, SUCCESS_MSG, null);
    }

    // 失败响应，自定义消息和状态码
    public static <T> ApiResponse<Void> error(ErrorCode errorCode) {
        return new ApiResponse<>(errorCode.getCode(), errorCode.getMessage(), null);
    }

    // 失败响应，自定义消息和状态码
    public static <T> ApiResponse<T> error(Integer code, String msg, T data) {
        return new ApiResponse<T>(code, msg, data);
    }

    public String toJsonString() {
        return JsonUtils.toJsonString(this);
    }
}
