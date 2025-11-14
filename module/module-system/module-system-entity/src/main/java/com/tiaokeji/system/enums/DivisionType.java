package com.tiaokeji.system.enums;

import lombok.Getter;

/**
 * 行政区划类型枚举
 */
@Getter
public enum DivisionType {
    COUNTRY("country", "国家"),
    PROVINCE("province", "省"),
    MUNICIPALITY("municipality", "直辖市"),
    AUTONOMOUS_REGION("autonomous_region", "自治区"),
    SPECIAL_ADMINISTRATIVE_REGION("special_administrative_region", "特别行政区"),
    PREFECTURE_LEVEL_CITY("prefecture_level_city", "地级市"),
    AUTONOMOUS_PREFECTURE("autonomous_prefecture", "自治州"),
    LEAGUE("league", "盟"),
    PREFECTURE("prefecture", "地区"),
    COUNTY_LEVEL_CITY("county_level_city", "县级市"),
    DISTRICT("district", "市辖区"),
    COUNTY("county", "县"),
    AUTONOMOUS_COUNTY("autonomous_county", "自治县"),
    BANNER("banner", "旗"),
    AUTONOMOUS_BANNER("autonomous_banner", "自治旗"),
    SPECIAL_DISTRICT("special_district", "特区"),
    FORESTRY_DISTRICT("forestry_district", "林区"),
    TOWN("town", "镇"),
    SUBDISTRICT("subdistrict", "街道"),
    TOWNSHIP("township", "乡"),
    ETHNIC_TOWNSHIP("ethnic_township", "民族乡"),
    SUMU("sumu", "苏木"),
    ETHNIC_SUMU("ethnic_sumu", "民族苏木");

    private final String code;
    private final String description;

    DivisionType(String code, String description) {
        this.code = code;
        this.description = description;
    }
}