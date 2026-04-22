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
 * 科研学术称号表
 * @TableName sci_academic_designation
 */
@TableName(value ="sci_academic_designation")
@Data
@ToString
public class SciAcademicDesignation implements Serializable {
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
     * 姓名
     */
    private String firstAuthor;

    /**
     * 称号名称
     */
    private String title;

    /**
     * 称号等级
     */
    private String level;

    /**
     * 证书编号
     */
    private String desNumber;

    /**
     * 获得时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appTime;

    /**
     * 项目下达部门
     */
    private String desDep;

    /**
     * 文件路径
     */
    private String path;

    /**
     * 项目状态
     */
    private Integer status;


    /**
     * 更新时间
     */

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime modified;
    /**
     * 更新时间
     */

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime created;


    /**
     * 备注
     */
    private String remark;
}