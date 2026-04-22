package com.hb0730.boot.admin.modules.sci.science.model.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 科研学术交流表
 * @TableName sci_academic_communicate
 */
@TableName(value ="sci_academic_communicate")
@Data
@ToString
public class SciAcademicCommunicate implements Serializable {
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
     * 会议名称
     */
    private String title;

    /**
     * 参与人员
     */
    private String participant;

    /**
     * 会议地点
     */
    private String spot;

    /**
     * 会议时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate comTime;

    /**
     * 主办单位
     */
    private String comDep;

    /**
     * 会议等级
     */
    private String level;

    /**
     * 是否发言
     */
    private String isState;

    /**
     * 是否发表论文
     */
    private String isPublish;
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