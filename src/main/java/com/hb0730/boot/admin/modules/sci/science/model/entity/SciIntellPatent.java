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
 * 科研知识产权专利表
 * @TableName sci_intell_patent
 */
@TableName(value ="sci_intell_patent")
@Data
@ToString
public class SciIntellPatent implements Serializable {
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
     * 专利号
     */
    private String patNumber;

    /**
     * 专利权人
     */
    private String proSource;

    /**
     * 颁发部门
     */
    private String patDep;

    /**
     * 发明人
     */
    private String firstAuthor;

    /**
     * 其他发明人
     */
    private String otherAuthor;

    /**
     * 申请时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appTime;

    /**
     * 授权时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate finishTime;

    /**
     * 专利类别
     */
    private String type;

    /**
     * 专利状态
     */
    private String patStatus;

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