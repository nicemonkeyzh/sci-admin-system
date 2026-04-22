package com.hb0730.boot.admin.modules.sci.science.service;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciMessage;
import com.hb0730.boot.admin.modules.sci.monitor.service.SciMessageService;
import com.hb0730.boot.admin.modules.sci.monitor.util.ExportFileUtil;
import com.hb0730.boot.admin.modules.sci.science.mapper.SciManagementTeamMapper;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementTeam;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementTeam;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciManagementTeamQuery;
import com.hb0730.boot.admin.security.model.UserInfo;
import com.hb0730.boot.admin.security.util.SecurityUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
* @author 31673
* @description 针对表【sci_management_team(科研人才团队表)】的数据库操作Service实现
* @createDate 2024-10-24 12:39:19
*/
@Service
public class SciManagementTeamService extends BaseServiceImpl<SciManagementTeamMapper, SciManagementTeam> {
    @Autowired
    private SciMessageService sciMessageService;

    public BasePage<SciManagementTeam> queryPage(SciManagementTeamQuery query) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        List<String> permissions = userInfo.getPermissions();
        if (!roles.contains("admin")) {
            if (permissions.contains("sci:man:plat:query:user")){
                query.setDepartment(userInfo.getDepartment());
            }else if (!permissions.contains("sci:man:plat:query:admin")){
                return new BasePage<>();
            }
        }
        Page<SciManagementTeam> page = new Page<>(query.getCurrent(), query.getSize());
        List<SciManagementTeam> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }
    public R<SciManagementTeam> updateById(String id, SciManagementTeam SciManagementTeam) {
        SciManagementTeam SciManagementTeam0 = getById(id);
        if (null == SciManagementTeam0) {
            return R.NG("不存在");
        }
        updateById(SciManagementTeam);
        return R.OK(SciManagementTeam);
    }
    @Transactional(rollbackFor = Exception.class)
    public R<SciManagementTeam> saveTeam(SciManagementTeam SciManagementTeam) {
        super.save(SciManagementTeam);
        return R.OK(SciManagementTeam);
    }
    public R<String> deleteByIds(List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return R.NG("参数不能为空");
        }
        removeByIds(ids);
        sciMessageService.deleteBySciIds(ids);
        return R.OK();
    }



    public void exportData(HttpServletResponse response, SciExportBo sciExportBo) {
        // 获取 query 字段，它是一个 Map<String, String>
        Map<String, String> queryMap = sciExportBo.getQuery();
        // 创建 SciManagementTeamQuery 对象
        SciManagementTeamQuery query = new SciManagementTeamQuery();
        ModelMapper modelMapper = new ModelMapper();
        // 将 queryMap 中的字段自动映射到 SciManagementTeamQuery 对象
        modelMapper.map(queryMap, query);
        List<SciManagementTeam> vos = this.baseMapper.queryPage(null,query);
        try {
            // 调用工具类导出数据
            ExportFileUtil.exportData(response,sciExportBo.getValues(), vos);
        } catch (IOException e) {
            // 处理异常
            e.printStackTrace();
        }
    }
}




