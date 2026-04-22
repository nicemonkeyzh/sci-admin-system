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
 * 科研获奖体育表
 * @TableName sci_scholarship_sport
 */
@TableName(value ="sci_scholarship_sport")
@Data
@ToString
public class SciScholarshipSportQuery extends BasePageQuery {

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
     * 体育项目名
     */
    private String sportName;

    /**
     * 获奖人
     */
    private String firstAuthor;

    /**
     * 比赛时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate sportTime;

    /**
     * 运动会级别
     */
    private String sportGrade;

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