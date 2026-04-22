package com.hb0730.boot.admin.modules.sci.science.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 科研人才团队表
 * @TableName sci_management_team
 */
@TableName(value ="sci_management_team")
@Data
@ToString
public class SciManagementTeam implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 负责人
     */
    private String principal;

    /**
     * 团队/人才名称
     */
    private String title;

    /**
     * 院系部门
     */
    private String department;

    /**
     * 类型
     */
    private String type;

    /**
     * 编号
     */
    private String teamNumber;

    /**
     * 团队/人才来源
     */
    private String teamSource;

    /**
     * 层次
     */
    private String level;

    /**
     * 资助总额
     */
    private Float supportBudget;

    /**
     * 批准部门
     */
    private String teamDep;

    /**
     * 获批时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate teamTime;

    /**
     * 项目路径
     */
    private String path;

    /**
     * 科研奖励
     */
    private Float bonus;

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