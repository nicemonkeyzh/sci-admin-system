package com.hb0730.boot.admin.modules.sci.science.mapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAchievementConversion;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAchievementConversionQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_achievement_conversion(科研成果转化表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciAchievementConversion
*/
public interface SciAchievementConversionMapper extends BaseMapper<SciAchievementConversion> {

    List<SciAchievementConversion> queryPage(Page<SciAchievementConversion> page, SciAchievementConversionQuery query);

    void updateByIds(Integer status, List<String> ids);
}




