package com.hb0730.boot.admin.modules.sci.science.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

/**
 * 科研获奖体育表
 * @TableName sci_scholarship_sport
 */
@TableName(value ="sci_scholarship_sport")
@Data
@ToString
public class SciScholarshipSport implements Serializable {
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
     * 体育项目名
     */
    private String sportName;

    /**
     * 获奖人
     */
    private String firstAuthor;

    /**
     * 比赛时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate sportTime;

    /**
     * 证书编号
     */
    private String sportNumber;

    /**
     * 获奖名次
     */
    private String sportCategory;

    /**
     * 运动会级别
     */
    private String sportGrade;

    /**
     * 颁奖部门
     */
    private String sportOrg;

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