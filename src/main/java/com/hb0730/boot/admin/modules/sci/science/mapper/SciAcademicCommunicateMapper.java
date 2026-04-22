package com.hb0730.boot.admin.modules.sci.science.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAcademicCommunicate;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAcademicCommunicateQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_academic_communicate(科研学术交流表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciAcademicCommunicate
*/
public interface SciAcademicCommunicateMapper extends BaseMapper<SciAcademicCommunicate> {

    List<SciAcademicCommunicate> queryPage(Page<SciAcademicCommunicate> page, SciAcademicCommunicateQuery query);

    int updateByIds(Integer status, List<String> ids);
}




