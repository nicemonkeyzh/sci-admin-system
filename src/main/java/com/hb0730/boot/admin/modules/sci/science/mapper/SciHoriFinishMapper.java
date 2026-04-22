package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciHoriFinish;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciHoriFinishQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_hori_finish(科研纵向结项验收表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciHoriFinish
*/
public interface SciHoriFinishMapper extends BaseMapper<SciHoriFinish> {

    List<SciHoriFinish> queryPage(Page<SciHoriFinish> page, SciHoriFinishQuery query);

    void updateByIds(Integer status, List<String> ids);
}




