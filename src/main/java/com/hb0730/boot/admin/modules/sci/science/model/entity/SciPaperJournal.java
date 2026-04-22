package com.hb0730.boot.admin.modules.sci.science.model.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hb0730.boot.admin.config.Excel.LocalDateTimeConverter;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 科研期刊论文表
 * @TableName sci_paper_journal
 */
@TableName(value ="sci_paper_journal")
@Data
public class SciPaperJournal implements Serializable {
    /**
     * id
     */
    @ExcelProperty("用户ID")
    @ColumnWidth(20)
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 填报者
     */
    @ExcelProperty("姓名")
    @ColumnWidth(20)
    private String nickname;

    /**
     * 工号
     */
    @ExcelProperty("工号")
    @ColumnWidth(20)
    private String username;

    /**
     * 院系部门
     */
    @ExcelProperty("院系部门")
    @ColumnWidth(20)
    private String department;

    /**
     * 期刊题目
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
     * 收录类别
     */
    private String type;

    /**
     * 期刊名称
     */
    private String jourName;

    /**
     * 卷期号
     */
    private String volume;

    /**
     * 页码
     */
    private String page;

    /**
     * 期刊时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate jourTime;

    /**
     * 字数
     */
    @ExcelProperty("字数")
    @ColumnWidth(20)
    private Float textNumber;

    /**
     * 科研奖金
     */
    @ExcelProperty("科研奖金")
    @ColumnWidth(20)
    private Float bonus;

    /**
     * 业绩点
     */
    @ExcelProperty("业绩点")
    @ColumnWidth(20)
    private String point;

    /**
     * 分区
     */
    @ExcelProperty("分区")
    @ColumnWidth(20)
    private String level;

    /**
     * 影响因子
     */
    @ExcelProperty("影响因子")
    @ColumnWidth(20)
    private Float impactFactor;

    /**
     * 文件路径
     */
    @ExcelProperty("文件路径")
    @ColumnWidth(20)
    private String path;

    /**
     * 项目状态
     */
    @ExcelProperty("项目状态")
    @ColumnWidth(20)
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
    @ExcelProperty("备注")
    @ColumnWidth(20)
    private String remark;
}