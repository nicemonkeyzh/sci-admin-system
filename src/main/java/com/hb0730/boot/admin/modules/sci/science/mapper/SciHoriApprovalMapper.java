package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciHoriApproval;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciHoriApprovalQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_hori_approval(科研纵向获批项目表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciHoriApproval
*/
public interface SciHoriApprovalMapper extends BaseMapper<SciHoriApproval> {

    List<SciHoriApproval> queryPage(Page<SciHoriApproval> page, SciHoriApprovalQuery query);

    void updateByIds(Integer status, List<String> ids);
}




