package com.tiaokeji.common.web.util;

import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.web.wrapper.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.io.PrintWriter;

public class ResponseUtils {

    public static void writeErrorCode(HttpServletResponse response, BusinessErrorCode errorCode) {
        write(response, ApiResponse.error(errorCode));
    }


    public static <T> void write(HttpServletResponse response, ApiResponse<T> data) {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);

        String respStr = data.toJsonString();
        response.setStatus(HttpServletResponse.SC_OK);
        response.setCharacterEncoding("UTF-8");
        try (PrintWriter writer = response.getWriter()) {
            writer.write(respStr);
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
