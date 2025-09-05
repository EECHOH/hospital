package com.ruoyi.domain;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.Date;

/**
 * 科室信息对象 departments
 *
 * @author ruoyi
 * @date 2025-07-04
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("departments")
public class Departments implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long deptId;

    /** 科室名称 */
    @Excel(name = "科室名称")
    private String deptName;

    /** 所属医院ID */
    @Excel(name = "所属医院ID")
    private Integer hospitalId;


    @Excel(name = "所属医院")
    @TableField(exist = false)
    private String hospitalName;

    /** 科室简介 */
    @Excel(name = "科室简介")
    private String description;
    @Excel(name = "创建时间")
    private Date createTime;
    @Excel(name = "更改时间")
    private Date updateTime;

    /** 删除标志（0=未删除，1=已删除） */
    private Integer deleted;

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("deptId", getDeptId())
                .append("deptName", getDeptName())
                .append("hospitalId", getHospitalId())
                .append("hospitalName", getHospitalName())
                .append("description", getDescription())
                .append("createTime", getCreateTime())
                .append("updateTime", getUpdateTime())
                .append("deleted", getDeleted())
                .toString();
    }


}
