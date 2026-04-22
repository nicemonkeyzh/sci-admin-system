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
 * 科研纵向结项验收表
 * @TableName sci_ver_finish
 */
@TableName(value ="sci_vertical_finish")
@Data
@ToString
public class SciVerFinish implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 填报者
     */
    private String nickname;

    /**
     * 工号
     */
    private String username;

    /**
     * 院系部门
     */
    private String department;

    /**
     * 项目名称
     */
    private String title;

    /**
     * 项目编号
     */
    private String proNumber;

    /**
     * 项目来源
     */
    private String proSource;

    /**
     * 项目级别
     */
    private String level;

    /**
     * 项目属性
     */
    private String property;

    /**
     * 项目下达部门
     */
    private String proDep;

    /**
     * 主持人
     */
    private String firstAuthor;

    /**
     * 其他作者
     */
    private String otherAuthor;

    /**
     * 结项时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate finishTime;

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