package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciScholarshipAward;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciScholarshipAwardQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_scholarship_award(科研奖金获批表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciScholarshipAward
*/
public interface SciScholarshipAwardMapper extends BaseMapper<SciScholarshipAward> {

    List<SciScholarshipAward> queryPage(Page<SciScholarshipAward> page, SciScholarshipAwardQuery query);

    void updateByIds(Integer status, List<String> ids);
}




