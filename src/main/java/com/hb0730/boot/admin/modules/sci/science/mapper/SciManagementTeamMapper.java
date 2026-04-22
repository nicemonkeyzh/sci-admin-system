package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementTeam;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciManagementTeamQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_management_team(科研人才团队表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciManagementTeam
*/
public interface SciManagementTeamMapper extends BaseMapper<SciManagementTeam> {

    List<SciManagementTeam> queryPage(Page<SciManagementTeam> page, SciManagementTeamQuery query);
}




