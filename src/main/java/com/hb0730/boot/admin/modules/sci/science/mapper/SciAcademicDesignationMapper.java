package com.hb0730.boot.admin.modules.sci.science.mapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAcademicDesignation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAcademicDesignationQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_academic_designation(科研学术称号表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciAcademicDesignation
*/
public interface SciAcademicDesignationMapper extends BaseMapper<SciAcademicDesignation> {

    List<SciAcademicDesignation> queryPage(Page<SciAcademicDesignation> page, SciAcademicDesignationQuery query);

    int updateByIds(Integer status, List<String> ids);
}




