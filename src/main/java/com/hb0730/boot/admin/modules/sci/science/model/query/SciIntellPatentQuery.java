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
 * 科研知识产权专利表
 * @TableName sci_intell_patent
 */
@TableName(value ="sci_intell_patent")
@Data
@ToString
public class SciIntellPatentQuery extends BasePageQuery {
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
    private String patNumber;

    /**
     * 颁发部门
     */
    private String patDep;

    /**
     * 第一发明人
     */
    private String firstAuthor;

    /**
     * 其他发明人
     */
    private String otherAuthor;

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
     * 授权时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate finishTime;

    /**
     * 专利类别
     */
    private String type;

    /**
     * 完成类型
     */
    private String patStatus;

    /**
     * 项目状态
     */
    private List<Integer> status;


}