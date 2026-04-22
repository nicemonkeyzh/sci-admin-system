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
 * @TableName sci_hori_finish
 */
@TableName(value ="sci_horizontal_finish")
@Data
@ToString
public class SciHoriFinish implements Serializable {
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
     * 项目名称
     */
    private String title;

    /**
     * 合同编号
     */
    private String proNumber;

    /**
     * 主持人
     */
    private String firstAuthor;

    /**
     * 总金额
     */
    private Float allBudget;

    /**
     * 已拨款
     */
    private Float supportBudget;

    /**
     * 结余经费
     */
    private Float remainBudget;

    /**
     * 协议单位
     */
    private String proDep;

    /**
     * 签订时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appTime;

    /**
     * 结项时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate finishTime;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;

    /**
     * 截止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;

    /**
     * 项目状态
     */
    private String proStatus;
    /**
     * 完成类型
     */
    private String type;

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