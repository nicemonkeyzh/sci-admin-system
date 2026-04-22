package com.hb0730.boot.admin.modules.sci.science.model.query;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
public class SciAchievementConversionQuery extends BasePageQuery {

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
     * 转让成果名称
     */
    private String title;

    /**
     * 转让类型
     */
    private String conType;


    /**
     * 第一参与人
     */
    private String firstAuthor;

    /**
     * 其它参与人
     */
    private String otherAuthor;

    /**
     * 转让单位
     */
    private String conDep;

    /**
     * 转让时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate conTime;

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