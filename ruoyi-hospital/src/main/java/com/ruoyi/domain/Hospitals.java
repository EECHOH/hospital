package com.ruoyi.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/*
  hospital_id    INT PRIMARY KEY AUTO_INCREMENT,
    hospital_name  VARCHAR(100) NOT NULL COMMENT '医院名称',
    hospital_level ENUM ('三级甲等', '三级乙等', '二级甲等', '一级', '其他') NOT NULL COMMENT '医院等级',
    address        VARCHAR(200) NOT NULL COMMENT '地址',
    phone          VARCHAR(20) COMMENT '联系电话',
    description    TEXT COMMENT '医院简介',
    create_time    DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time    DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted        TINYINT(1) DEFAULT 0 COMMENT '删除标志（0=未删除，1=已删除）'
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("hospitals") //该实体和医院表单一一对应
public class Hospitals implements Serializable {
    @TableId(type = IdType.AUTO) //自动增长
    private Long hospitalId;

    /** 医院名称 */
    @Excel(name = "医院名称")
    private String hospitalName;

    /** 医院等级 */
    @Excel(name = "医院等级")
    private String hospitalLevel;

    /** 地址 */
    @Excel(name = "地址")
    private String address;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 医院简介 */
    @Excel(name = "医院简介")
    private String description;
    private Date createTime;
    private Date updateTime;
    @TableLogic
    private Integer deleted;//逻辑删除对象
}
