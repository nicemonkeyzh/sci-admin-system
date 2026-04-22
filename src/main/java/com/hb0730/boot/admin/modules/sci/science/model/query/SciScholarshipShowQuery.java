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
 * 科研获奖音美表
 * @TableName sci_scholarship_show
 */
@TableName(value ="sci_scholarship_show")
@Data
@ToString
public class SciScholarshipShowQuery extends BasePageQuery {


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
     * 参赛作品
     */
    private String title;

    /**
     * 比赛名称
     */
    private String showName;

    /**
     * 第一作者
     */
    private String firstAuthor;

    /**
     * 主办单位
     */
    private String showOrg;

    /**
     * 其他作者
     */
    private String otherAuthor;

    /**
     * 获奖时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate showTime;

    /**
     * 奖励类别
     */
    private String showGrade;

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