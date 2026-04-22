package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciScholarshipShow;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciScholarshipShowQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_scholarship_show(科研获奖音美表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciScholarshipShow
*/
public interface SciScholarshipShowMapper extends BaseMapper<SciScholarshipShow> {

    List<SciScholarshipShow> queryPage(Page<SciScholarshipShow> page, SciScholarshipShowQuery query);

    void updateByIds(Integer status, List<String> ids);
}




