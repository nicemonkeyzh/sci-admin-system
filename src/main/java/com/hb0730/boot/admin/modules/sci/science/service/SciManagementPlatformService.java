package com.hb0730.boot.admin.modules.sci.science.service;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.monitor.service.SciMessageService;
import com.hb0730.boot.admin.modules.sci.monitor.util.ExportFileUtil;
import com.hb0730.boot.admin.modules.sci.science.mapper.SciManagementPlatformMapper;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementPlatform;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciManagementPlatformQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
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
* @description 针对表【sci_management_platform(科研平台管理表)】的数据库操作Service实现
* @createDate 2024-10-24 12:39:19
*/
@Service
public class SciManagementPlatformService extends BaseServiceImpl<SciManagementPlatformMapper, SciManagementPlatform>
    implements IService<SciManagementPlatform> {
    @Autowired
    private SciMessageService sciMessageService;

    public BasePage<SciManagementPlatform> queryPage(SciManagementPlatformQuery query) {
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
        Page<SciManagementPlatform> page = new Page<>(query.getCurrent(), query.getSize());
        List<SciManagementPlatform> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }
    public R<SciManagementPlatform> updateById(String id, SciManagementPlatform SciManagementPlatform) {
        SciManagementPlatform SciManagementPlatform0 = getById(id);
        if (null == SciManagementPlatform0) {
            return R.NG("不存在");
        }
        updateById(SciManagementPlatform);
        return R.OK(SciManagementPlatform);
    }
    @Transactional(rollbackFor = Exception.class)
    public R<SciManagementPlatform> savePlatform(SciManagementPlatform SciManagementPlatform) {
        super.save(SciManagementPlatform);
        return R.OK(SciManagementPlatform);
    }
    // 构建SciManagementPlatform对象，避免直接修改原始对象
    public R<String> deleteByIds(List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return R.NG("参数不能为空");
        }
        removeByIds(ids);
        sciMessageService.deleteBySciIds(ids);
        return R.OK();
    }



    public void exportData(
            HttpServletResponse response,
            SciExportBo<SciManagementPlatformQuery> sciExportBo
    ) {
        ExportFileUtil.exportByQuery(
                response,
                sciExportBo,
                query -> this.baseMapper.queryPage(null, query)
        );
    }
}




