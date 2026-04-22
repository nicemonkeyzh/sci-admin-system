package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciWorkLearning;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciWorkLearningQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_work(科研学术著作表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciWork
*/
public interface SciWorkLearningMapper extends BaseMapper<SciWorkLearning> {

    List<SciWorkLearning> queryPage(Page<SciWorkLearning> page, SciWorkLearningQuery query);

    int updateByIds(Integer status, List<String> ids);
}




