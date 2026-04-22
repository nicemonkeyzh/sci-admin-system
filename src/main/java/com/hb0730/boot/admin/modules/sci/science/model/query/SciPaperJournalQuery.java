package com.hb0730.boot.admin.modules.sci.science.model.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hb0730.boot.admin.data.domain.BasePageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString
public class SciPaperJournalQuery  extends BasePageQuery{

    /**
     * 填报者
     */
    private String nickname;

    /**
     * 工号
     */
    private String username;

    /**
     * 院系部门
     */
    private String department;

    /**
     * 期刊题目
     */
    private String title;

    /**
     * 第一作者
     */
    private String firstAuthor;

    /**
     * 其他作者
     */
    private String otherAuthor;

    /**
     * 分区
     */
    private String level;

    /**
     * 收录类别
     */
    private String type;

    /**
     * 期刊名称
     */
    private String jourName;
    /**
     * 发表时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate jourTime;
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
