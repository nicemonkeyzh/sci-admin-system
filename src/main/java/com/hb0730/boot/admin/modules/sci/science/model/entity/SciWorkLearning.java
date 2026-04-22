package com.hb0730.boot.admin.modules.sci.science.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

/**
 * 科研学术著作表
 * @TableName sci_work
 */
@TableName(value ="sci_work_learning")
@Data
@ToString
public class SciWorkLearning implements Serializable {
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
     * 著作题目
     */
    private String title;

    /**
     * 第一作者
     */
    private String firstAuthor;

    /**
     * 其他作者
     */
    private String otherAuthor;

    /**
     * ISBN
     */
    private String isbn;

    /**
     * 出版社
     */
    private String press;

    /**
     * CIP核字
     */
    private String cip;

    /**
     * 著作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate workTime;

    /**
     * 字数
     */
    private Float textNumber;


    /**
     * 业绩点
     */
    private String point;

    /**
     * 科研奖金
     */
    private Float bonus;


    /**
     * 出版社类型
     */
    private String level;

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
     * 著作类型
     */
    private String type;

    /**
     * 备注
     */
    private String remark;
}