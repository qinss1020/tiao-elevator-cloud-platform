package com.tiaokeji.system.entity;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import com.tiaokeji.system.enums.DivisionLevel;
import com.tiaokeji.system.enums.DivisionStatus;
import com.tiaokeji.system.enums.DivisionType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 行政区划实体类
 * 支持国家、省、市、区县、乡镇等多级结构
 */
@Data
@Entity
@Table(name = "sys_administrative_division")
@EqualsAndHashCode(callSuper = true)
public class SysAdministrativeDivision extends BaseEntity {

    /**
     * 行政区划代码（国家标准）
     */
    @Column(name = "division_code", unique = true, nullable = false, length = 12)
    @Comment("行政区划代码")
    private String divisionCode;

    /**
     * 行政区划名称
     */
    @Column(name = "division_name", nullable = false, length = 100)
    @Comment("行政区划名称")
    private String divisionName;

    /**
     * 行政区划简称
     */
    @Column(name = "short_name", length = 50)
    @Comment("行政区划简称")
    private String shortName;

    /**
     * 行政区划类型
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "division_type", nullable = false, length = 20)
    @Comment("行政区划类型")
    private DivisionType divisionType;

    /**
     * 行政区划级别
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "division_level", nullable = false, length = 20)
    @Comment("行政区划级别")
    private DivisionLevel divisionLevel;

    /**
     * 上级行政区划
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @Comment("上级行政区划ID")
    private SysAdministrativeDivision parent;

    /**
     * 下级行政区划列表
     */
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("divisionCode ASC")
    private List<SysAdministrativeDivision> children = new ArrayList<>();

    /**
     * 拼音缩写
     */
    @Column(name = "pinyin_abbr", length = 50)
    @Comment("拼音缩写")
    private String pinyinAbbr;

    /**
     * 完整拼音
     */
    @Column(name = "pinyin_full", length = 100)
    @Comment("完整拼音")
    private String pinyinFull;

    /**
     * 经度
     */
    @Column(name = "longitude", precision = 10, scale = 6)
    @Comment("经度")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @Column(name = "latitude", precision = 10, scale = 6)
    @Comment("纬度")
    private BigDecimal latitude;

    /**
     * 排序号
     */
    @Column(name = "sort_order", nullable = false)
    @Comment("排序号")
    private Integer sortOrder = 0;

    /**
     * 状态
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    @Comment("状态")
    private DivisionStatus status = DivisionStatus.ENABLED;

    /**
     * 备注
     */
    @Column(name = "remark", length = 500)
    @Comment("备注")
    private String remark;

    // 便捷方法
    public boolean isRoot() {
        return parent == null;
    }

    public boolean hasChildren() {
        return children != null && !children.isEmpty();
    }
}