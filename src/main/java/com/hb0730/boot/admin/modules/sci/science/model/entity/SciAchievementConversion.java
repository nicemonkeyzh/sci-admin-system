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
 * 科研成果转化表
 * @TableName sci_achievement_conversion
 */
@TableName(value ="sci_achievement_conversion")
@Data
@ToString
public class SciAchievementConversion implements Serializable {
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
     * 转让成果名称
     */
    private String title;

    /**
     * 转让类型
     */
    private String conType;

    /**
     * 转让到账经费(万)
     */
    private Float supportBudget;

    /**
     * 第一参与人
     */
    private String firstAuthor;

    /**
     * 其它参与人
     */
    private String otherAuthor;

    /**
     * 转让单位
     */
    private String conDep;

    /**
     * 转让时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate conTime;

    /**
     * 业绩点
     */
    private String point;

    /**
     * 科研奖金
     */
    private Float bonus;

    /**
     * 文件路径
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