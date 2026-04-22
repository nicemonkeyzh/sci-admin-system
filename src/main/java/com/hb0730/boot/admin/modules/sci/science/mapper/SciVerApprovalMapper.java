package com.hb0730.boot.admin.modules.sci.science.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciVerApproval;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciVerApprovalQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_ver_approval(科研纵向获批项目表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciVerApproval
*/
public interface SciVerApprovalMapper extends BaseMapper<SciVerApproval> {

    List<SciVerApproval> queryPage(Page<SciVerApproval> page, SciVerApprovalQuery query);

    void updateByIds(Integer status, List<String> ids);
}




