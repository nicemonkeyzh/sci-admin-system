package com.hb0730.boot.admin.modules.sci.science.mapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciScholarshipSport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciScholarshipSportQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_scholarship_sport(科研获奖体育表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciScholarshipSport
*/
public interface SciScholarshipSportMapper extends BaseMapper<SciScholarshipSport> {

    List<SciScholarshipSport> queryPage(Page<SciScholarshipSport> page, SciScholarshipSportQuery query);

    void updateByIds(Integer status, List<String> ids);
}




