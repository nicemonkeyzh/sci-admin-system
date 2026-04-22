package com.hb0730.boot.admin.modules.sci.science.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

/**
 * 科研奖金获批表
 * @TableName sci_scholarship_award
 */
@TableName(value ="sci_scholarship_award")
@Data
@ToString
public class SciScholarshipAward implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 工号
     */
    private String username;

    /**
     * 填报者
     */
    private String nickname;

    /**
     * 院系部门
     */
    private String department;

    /**
     * 获奖成果名称
     */
    private String title;

    /**
     * 奖励名称
     */
    private String awardName;

    /**
     * 第一获奖人
     */
    private String firstAuthor;

    /**
     * 其它获奖人
     */
    private String otherAuthor;

    /**
     * 奖项下达部门
     */
    private String awardDep;

    /**
     * 证书编号
     */
    private String awardNumber;

    /**
     * 获奖时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate awardTime;

    /**
     * 奖励等级
     */
    private String awardCategory;

    /**
     * 获奖级别
     */
    private String awardGrade;

    /**
     * 业绩点
     */
    private String point;

    /**
     * 科研奖金
     */
    private Float bonus;

    /**
     * 项目路径
     */
    private String path;
    /**
     * 项目状态
     */
    private Integer status;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime created;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime modified;

    /**
     * 备注
     */
    private String remark;
}