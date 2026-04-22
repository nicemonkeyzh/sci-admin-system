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
import java.util.Date;
import java.util.List;


@TableName(value ="sci_academic_designation")
@Data
@ToString
public class SciAcademicDesignationQuery extends BasePageQuery {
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
     * 姓名
     */
    private String firstAuthor;

    /**
     * 称号名称
     */
    private String title;

    /**
     * 称号等级
     */
    private String level;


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
     * 项目下达部门
     */
    private String desDep;

    /**
     * 获得时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appTime;

    /**
     * 项目状态
     */
    private List<Integer> status;

}