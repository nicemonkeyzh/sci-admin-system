package com.hb0730.boot.admin.modules.sci.science.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciPaperConference;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;

import java.time.LocalDate;
import java.util.List;

public interface SciPaperConferenceMapper extends BaseMapper<SciPaperConference> {

//    @Select("select *  from sci_paper_conference")
    List<SciPaperConference> findAll(String sqlTableName, List<String> selectedFields, LocalDate startTime, LocalDate endTime,String timeType);

    List<SciPaperConference> queryPage(Page<SciPaperConference> page, SciPaperConferenceQuery query);


    int updateByIds(Integer status, List<String> ids);
}
