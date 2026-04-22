package com.hb0730.boot.admin.modules.sci.monitor.model.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.hb0730.boot.admin.config.Excel.LocalDateTimeConverter;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * 科研业绩管理实体类
 */
@ToString
@TableName(value = "sci_sum")
@Data
public class SciSum {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 院系部门
     */
    @ExcelProperty("院系部门")
    private String department;

    /**
     * 项目类型
     */
    @ExcelProperty("项目类型")
    private String type;

    /**
     * 申请人昵称
     */
    @ExcelProperty("申请人")
    private String nickname;

    /**
     * 申请人工号
     */
    @ExcelProperty("工号")
    private String username;

    /**
     * 题目/获奖名称
     */
    @ExcelProperty("题目/获奖名称")
    private String title;

    /**
     * 发表/出版时间
     */
    @ExcelProperty(value = "发表/出版时间", converter = LocalDateTimeConverter.class)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String sumTime;

    /**
     * 发表刊物/项目来源
     */
    @ExcelProperty("发表刊物/项目来源")
    private String sumName;

    /**
     * 刊物类型
     */
    @ExcelProperty("刊物类型")
    private String level;

    /**
     * 备注
     */
    @ExcelProperty("备注")
    private String remark;

    /**
     * 业绩点
     */
    @ExcelProperty("业绩点")
    private String point;

    /**
     * 科研奖金（万）
     */
    @ExcelProperty("科研奖金")
    private Float bonus;

    /**
     * 更新时间
     */

    @ExcelProperty(value = "更新时间",converter = LocalDateTimeConverter.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime created;

}
