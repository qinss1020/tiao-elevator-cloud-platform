package com.tiaokeji.system.enums;

import lombok.Getter;

/**
 * 行政区划级别枚举
 */
@Getter
public enum DivisionLevel {
    COUNTRY_LEVEL(1, "国家级"),
    PROVINCE_LEVEL(2, "省级"),
    CITY_LEVEL(3, "地级"),
    COUNTY_LEVEL(4, "县级"),
    TOWN_LEVEL(5, "乡级");

    private final Integer level;
    private final String description;

    DivisionLevel(Integer level, String description) {
        this.level = level;
        this.description = description;
    }
}