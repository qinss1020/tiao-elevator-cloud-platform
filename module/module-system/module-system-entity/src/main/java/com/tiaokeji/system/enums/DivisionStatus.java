package com.tiaokeji.system.enums;

import lombok.Getter;

/**
 * 行政区划状态枚举
 */
@Getter
public enum DivisionStatus {
    ENABLED("enabled", "启用"),
    DISABLED("disabled", "停用"),
    HISTORICAL("historical", "历史数据");

    private final String code;
    private final String description;

    DivisionStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }
}