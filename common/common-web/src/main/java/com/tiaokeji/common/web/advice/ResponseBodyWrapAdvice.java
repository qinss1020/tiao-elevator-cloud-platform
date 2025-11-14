package com.tiaokeji.common.web.advice;

import com.tiaokeji.common.json.util.JsonUtils;
import com.tiaokeji.common.web.annotation.IgnoreResponseWrap;
import com.tiaokeji.common.web.wrapper.ApiResponse;
import jakarta.annotation.Nonnull;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


@RestControllerAdvice
public class ResponseBodyWrapAdvice implements ResponseBodyAdvice<Object> {
    
    /**
     * 支持所有Controller
     */
    @Override
    public boolean supports(MethodParameter returnType, @Nonnull Class converterType) {
        // 检查方法或类上是否有排除注解
        return !returnType.hasMethodAnnotation(IgnoreResponseWrap.class) &&
                !returnType.getContainingClass().isAnnotationPresent(IgnoreResponseWrap.class);
    }
    
    /**
     * 包装返回结果 - 智能区分Spring默认错误响应和业务响应
     */
    @Override
    public Object beforeBodyWrite(Object body, @Nonnull MethodParameter returnType,
                                  @Nonnull MediaType selectedContentType, @Nonnull Class selectedConverterType,
                                  @Nonnull ServerHttpRequest request, @Nonnull ServerHttpResponse response) {

        // 如果已经是ApiResponse类型，直接返回（包括错误响应）
        if (body instanceof ApiResponse<?>) {
            return body;
        }


        // 如果是String类型，需要特殊处理（避免转换异常）
        if (body instanceof String) {
            return JsonUtils.toJsonString(ApiResponse.success(body));
        }

        // 如果是void类型
        if (body == null && returnType.getParameterType().equals(void.class)) {
            return ApiResponse.success();
        }

        // 其他所有情况，包装成成功响应
        return ApiResponse.success(body);
    }

}