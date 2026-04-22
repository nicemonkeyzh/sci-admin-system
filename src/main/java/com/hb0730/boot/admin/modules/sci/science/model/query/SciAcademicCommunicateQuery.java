package com.hb0730.boot.admin.modules.sci.science.model.query;

import com.hb0730.boot.admin.data.domain.BasePageQuery;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Data
@ToString
public class SciAcademicCommunicateQuery extends BasePageQuery {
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
     * 参与人员
     */
    private String participant;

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
     * 会议等级
     */
    private String level;


    /**
     * 项目状态
     */
    private List<Integer> status;

}
