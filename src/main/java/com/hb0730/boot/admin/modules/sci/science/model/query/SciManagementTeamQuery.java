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

/**
 * 科研人才团队表
 * @TableName sci_management_team
 */
@TableName(value ="sci_management_team")
@Data
@ToString
public class SciManagementTeamQuery extends BasePageQuery {

    /**
     * 团队/人才名称
     */
    private String title;

    /**
     * 院系部门
     */
    private String department;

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