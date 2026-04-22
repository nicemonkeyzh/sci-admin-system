package com.hb0730.boot.admin.modules.sci.science.service;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciMessage;
import com.hb0730.boot.admin.modules.sci.monitor.service.SciMessageService;
import com.hb0730.boot.admin.modules.sci.monitor.util.ExportFileUtil;
import com.hb0730.boot.admin.modules.sci.science.mapper.SciIntellSoftwareMapper;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellSoftware;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellSoftware;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellSoftwareQuery;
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
* @description 针对表【sci_intell_software(科研知识产权软著表)】的数据库操作Service实现
* @createDate 2024-10-24 12:39:19
*/
@Service
public class SciIntellSoftwareService extends BaseServiceImpl<SciIntellSoftwareMapper, SciIntellSoftware>
    implements IService<SciIntellSoftware> {
    @Autowired
    private SciMessageService sciMessageService;

    public BasePage<SciIntellSoftware> queryPage(SciIntellSoftwareQuery query) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        List<String> permissions = userInfo.getPermissions();
        List<Integer> statusList = query.getStatus() == null ? new ArrayList<>() : new ArrayList<>(query.getStatus());
        if (!roles.contains("admin")) {
            if (permissions.contains("sci:ach:set:query:dep_head")) {
                if (statusList.isEmpty()) {
                    statusList.add(3);
                    statusList.add(1);
                    statusList.add(5);
                }else{
                    statusList.retainAll(Arrays.asList(3, 1, 5));
                }
                query.setDepartment(userInfo.getDepartment());
            } else if (permissions.contains("sci:ach:set:query:sch_head")) {
                if (statusList.isEmpty()) {
                    statusList.add(2);
                    statusList.add(4);
                    statusList.add(5);
                }else{
                    statusList.retainAll(Arrays.asList(2, 4, 5));
                }
            }else if (permissions.contains("sci:ach:set:query:reviewer")) {
                statusList.retainAll(Collections.singletonList(5));
            } else if (permissions.contains("sci:ach:set:query:user")) {
                query.setUsername(userInfo.getUsername());
            } else  return new BasePage<>();
        }
        Page<SciIntellSoftware> page = new Page<>(query.getCurrent(), query.getSize());
        query.setStatus(statusList);
        List<SciIntellSoftware> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }
    public R<SciIntellSoftware> updateById(String id, SciIntellSoftware SciIntellSoftware) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        SciMessage sciMessage = new SciMessage();
        SciIntellSoftware SciIntellSoftware0 = getById(id);
        if (null == SciIntellSoftware0) {
            return R.NG("不存在");
        }
        if (!roles.contains("admin")) {
            if(SciIntellSoftware0.getStatus() == 5 ){
                List<String> sciIds = new ArrayList<>();
                sciIds.add(id);
                sciMessageService.deleteBySciIds(sciIds);
                sciMessage.setStatus(4);
                sciMessage.setType("AchSet");
                sciMessage.setSciId(id);
                sciMessage.setUsername(SciIntellSoftware.getUsername());
                sciMessage.setDepartment(SciIntellSoftware.getDepartment());
                SciIntellSoftware.setStatus(4);
                sciMessageService.saveMessage(sciMessage);
            }else {
                SciIntellSoftware.setStatus(null);
            }
        }
        updateById(SciIntellSoftware);
        return R.OK(SciIntellSoftware);
    }
    @Transactional(rollbackFor = Exception.class)
    public R<SciIntellSoftware> saveSoftware(SciIntellSoftware SciIntellSoftware) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        // 使用工厂方法构建SciIntellSoftware对象
        SciIntellSoftware communicate = buildSoftware(SciIntellSoftware, userInfo);
        super.save(communicate);
        return R.OK(communicate);
    }
    // 构建SciIntellSoftware对象，避免直接修改原始对象
    private SciIntellSoftware buildSoftware(SciIntellSoftware SciIntellSoftware, UserInfo userInfo) {
        SciIntellSoftware.setDepartment(userInfo.getDepartment());
        SciIntellSoftware.setUsername(userInfo.getUsername());
        SciIntellSoftware.setNickname(userInfo.getNickname());
        SciIntellSoftware.setStatus(3); // 默认状态为1，必要时可以改为常量
        return SciIntellSoftware;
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
        // 创建 SciIntellSoftwareQuery 对象
        SciIntellSoftwareQuery query = new SciIntellSoftwareQuery();
        ModelMapper modelMapper = new ModelMapper();
        // 将 queryMap 中的字段自动映射到 SciIntellSoftwareQuery 对象
        modelMapper.map(queryMap, query);
        List<SciIntellSoftware> vos = this.baseMapper.queryPage(null,query);
        try {
            // 调用工具类导出数据
            ExportFileUtil.exportData(response,sciExportBo.getValues(), vos);
        } catch (IOException e) {
            // 处理异常
            e.printStackTrace();
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public R<String> updateByIds(Integer status, List<String> ids) {
        sciMessageService.updateByIds(status,ids);
        this.baseMapper.updateByIds(status, ids);
        return R.OK("审批成功");
    }
}




