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
 * 科研纵向结项验收表
 * @TableName sci_hori_finish
 */
@TableName(value ="sci_hori_finish")
@Data
@ToString
public class SciHoriFinishQuery extends BasePageQuery {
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
     * 负责人
     */
    private String firstAuthor;

    /**
     * 总金额
     */
    private Float allBudget;

    /**
     * 协议单位
     */
    private String proDep;

    /**
     * 签订时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appTime;

    /**
     * 开始时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;

    /**
     * 截止时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;

    /**
     * 项目状态
     */
    private List<Integer> status;
}