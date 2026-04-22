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
 * 科研奖金获批表
 * @TableName sci_scholarship_award
 */
@TableName(value ="sci_scholarship_award")
@Data
@ToString
public class SciScholarshipAwardQuery extends BasePageQuery {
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
     * 获奖成果名称
     */
    private String title;

    /**
     * 奖励名称
     */
    private String awardName;

    /**
     * 第一获奖人
     */
    private String firstAuthor;

    /**
     * 其它获奖人
     */
    private String otherAuthor;

    /**
     * 奖项下达部门
     */
    private String awardDep;


    /**
     * 获奖时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate awardTime;

    /**
     * 奖励等级
     */
    private String awardCategory;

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

    /**
     * 项目状态
     */
    private List<Integer> status;
}