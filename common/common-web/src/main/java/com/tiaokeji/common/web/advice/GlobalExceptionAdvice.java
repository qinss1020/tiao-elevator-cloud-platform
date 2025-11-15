package com.tiaokeji.common.web.advice;


import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.core.exception.GlobalException;
import com.tiaokeji.common.web.wrapper.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionAdvice {


    /**
     * 处理全局业务异常
     *
     * @param e 异常信息
     * @return 统一响应结果
     */
    @ExceptionHandler(value = GlobalException.class)
    public ApiResponse<Void> handleGlobalException(GlobalException e) {
        log.error(e.getMessage(), e);
        return ApiResponse.error(e);
    }


    /**
     * 处理验证异常 - Hibernate Validator 验证失败
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Map<String, String>> handleValidationException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        log.warn("参数验证失败: {}", errors);
        return ApiResponse.error(BusinessErrorCode.BAD_REQUEST.getCode(), "参数验证失败", errors);
    }

    /**
     * 处理绑定异常
     */
    @ExceptionHandler(BindException.class)
    public ApiResponse<Map<String, String>> handleBindException(BindException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        log.warn("绑定异常: {}", errors);
        return ApiResponse.error(BusinessErrorCode.BAD_REQUEST.getCode(), "参数验证失败", errors);
    }

    /**
     * 处理资源未找到异常
     *
     * @param e
     * @return
     */
    @ExceptionHandler(value = {NoResourceFoundException.class, NoHandlerFoundException.class})
    public ApiResponse<Void> handleNoResourceFoundException(Exception e) {
        log.error(e.getMessage());
        return ApiResponse.error(BusinessErrorCode.NOT_FOUND.getCode(), e.getMessage(), null);
    }

    /**
     * 处理方法不允许异常
     *
     * @param e e
     * @return 统一响应结果
     */
    @ExceptionHandler(value = {HttpRequestMethodNotSupportedException.class})
    public ApiResponse<Void> handleMethodNotAllowedException(Exception e) {
        log.error(e.getMessage());
        return ApiResponse.error(BusinessErrorCode.METHOD_NOT_ALLOWED.getCode(), e.getMessage(), null);
    }


    /**
     * 处理其他未捕获的异常
     */
    @ExceptionHandler(value = Exception.class)
    public ApiResponse<Void> OtherExceptionAdvice(Exception e) {
        log.error(e.getMessage(), e);
        return ApiResponse.error(BusinessErrorCode.UNKNOWN_ERROR.getCode(), e.getMessage(), null);

    }

}
