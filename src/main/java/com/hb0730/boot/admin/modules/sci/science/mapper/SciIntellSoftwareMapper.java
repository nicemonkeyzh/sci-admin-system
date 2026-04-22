package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellSoftware;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellSoftwareQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_intell_software(科研知识产权软著表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciIntellSoftware
*/
public interface SciIntellSoftwareMapper extends BaseMapper<SciIntellSoftware> {

    List<SciIntellSoftware> queryPage(Page<SciIntellSoftware> page, SciIntellSoftwareQuery query);

    void updateByIds(Integer status, List<String> ids);
}




