package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellPatent;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellPatentQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_intell_patent(科研知识产权专利表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciIntellPatent
*/
public interface SciIntellPatentMapper extends BaseMapper<SciIntellPatent> {

    List<SciIntellPatent> queryPage(Page<SciIntellPatent> page, SciIntellPatentQuery query);

    void updateByIds(Integer status, List<String> ids);
}




