package com.hb0730.boot.admin.modules.sci.science.model.query;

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

@Data
@ToString
public class SciAchievementSetupQuery extends BasePageQuery {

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
     * 成果名称
     */
    private String title;

    /**
     * 采纳级别
     */
    private String level;

    /**
     * 第一完成人
     */
    private String firstAuthor;

    /**
     * 其它参与人
     */
    private String otherAuthor;

    /**
     * 采纳部门
     */
    private String setupDep;


    /**
     * 采纳时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate setupTime;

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