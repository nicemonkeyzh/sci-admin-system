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
 * 科研平台管理表
 * @TableName sci_management_platform
 */
@TableName(value ="sci_management_platform")
@Data
@ToString
public class SciManagementPlatform implements Serializable {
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
     * 院系部门
     */
    private String department;

    /**
     * 平台名称
     */
    private String title;

    /**
     * 编号
     */
    private String platNumber;

    /**
     * 层次
     */
    private String level;

    /**
     * 批准部门
     */
    private String platDep;

    /**
     * 获批时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate platTime;

    /**
     * 项目路径
     */
    private String path;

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