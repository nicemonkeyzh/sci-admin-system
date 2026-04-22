package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAchievementSetup;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAchievementSetupQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_achievement_setup(科研成果建设表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciAchievementSetup
*/
public interface SciAchievementSetupMapper extends BaseMapper<SciAchievementSetup> {

    List<SciAchievementSetup> queryPage(Page<SciAchievementSetup> page, SciAchievementSetupQuery query);

    void updateByIds(Integer status, List<String> ids);
}




