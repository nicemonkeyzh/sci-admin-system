package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciVerFinish;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciVerFinishQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_ver_finish(科研纵向结项验收表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciVerFinish
*/
public interface SciVerFinishMapper extends BaseMapper<SciVerFinish> {

    List<SciVerFinish> queryPage(Object o, SciVerFinishQuery query);

    void updateByIds(Integer status, List<String> ids);
}




