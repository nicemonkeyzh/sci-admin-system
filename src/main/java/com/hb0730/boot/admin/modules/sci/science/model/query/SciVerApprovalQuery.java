package com.hb0730.boot.admin.modules.sci.science.model.query;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.hb0730.boot.admin.data.domain.BasePageQuery;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 科研纵向获批项目表
 * @TableName sci_ver_approval
 */
@TableName(value ="sci_ver_approval")
@Data
@ToString
public class SciVerApprovalQuery extends BasePageQuery {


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
     * 项目下达部门
     */
    private String proDep;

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
     * 主持人
     */
    private String firstAuthor;

    /**
     * 项目参与人员
     */
    private String otherAuthor;

    /**
     * 立项时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appTime;

    /**
     * 项目状态
     */
    private List<Integer> status;

    /**
     *  开始时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;
    /**
     * 结束时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;


}