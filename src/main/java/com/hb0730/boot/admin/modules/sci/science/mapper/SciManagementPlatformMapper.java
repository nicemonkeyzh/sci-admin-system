package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellSoftware;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementPlatform;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellSoftwareQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciManagementPlatformQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_management_platform(科研平台管理表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciManagementPlatform
*/
public interface SciManagementPlatformMapper extends BaseMapper<SciManagementPlatform> {

    List<SciManagementPlatform> queryPage(Page<SciManagementPlatform> page, SciManagementPlatformQuery query);
}




