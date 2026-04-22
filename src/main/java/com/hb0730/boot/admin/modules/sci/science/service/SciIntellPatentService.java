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
import com.hb0730.boot.admin.modules.sci.science.mapper.SciIntellPatentMapper;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellPatent;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellPatent;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellPatentQuery;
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
* @description 针对表【sci_intell_patent(科研知识产权专利表)】的数据库操作Service实现
* @createDate 2024-10-24 12:39:19
*/
@Service
public class SciIntellPatentService extends BaseServiceImpl<SciIntellPatentMapper, SciIntellPatent>
    implements IService<SciIntellPatent> {
    @Autowired
    private SciMessageService sciMessageService;

    public BasePage<SciIntellPatent> queryPage(SciIntellPatentQuery query) {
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
        Page<SciIntellPatent> page = new Page<>(query.getCurrent(), query.getSize());
        query.setStatus(statusList);
        List<SciIntellPatent> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }
    public R<SciIntellPatent> updateById(String id, SciIntellPatent SciIntellPatent) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        SciMessage sciMessage = new SciMessage();
        SciIntellPatent SciIntellPatent0 = getById(id);
        if (null == SciIntellPatent0) {
            return R.NG("不存在");
        }
        if (!roles.contains("admin")) {
            if(SciIntellPatent0.getStatus() == 5 ){
                List<String> sciIds = new ArrayList<>();
                sciIds.add(id);
                sciMessageService.deleteBySciIds(sciIds);
                sciMessage.setStatus(4);
                sciMessage.setType("AchSet");
                sciMessage.setSciId(id);
                sciMessage.setUsername(SciIntellPatent.getUsername());
                sciMessage.setDepartment(SciIntellPatent.getDepartment());
                SciIntellPatent.setStatus(4);
                sciMessageService.saveMessage(sciMessage);
            }else {
                SciIntellPatent.setStatus(null);
            }
        }
        updateById(SciIntellPatent);
        return R.OK(SciIntellPatent);
    }
    @Transactional(rollbackFor = Exception.class)
    public R<SciIntellPatent> savePatent(SciIntellPatent SciIntellPatent) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        // 使用工厂方法构建SciIntellPatent对象
        SciIntellPatent communicate = buildPatent(SciIntellPatent, userInfo);
        super.save(communicate);
        return R.OK(communicate);
    }
    // 构建SciIntellPatent对象，避免直接修改原始对象
    private SciIntellPatent buildPatent(SciIntellPatent SciIntellPatent, UserInfo userInfo) {
        SciIntellPatent.setDepartment(userInfo.getDepartment());
        SciIntellPatent.setUsername(userInfo.getUsername());
        SciIntellPatent.setNickname(userInfo.getNickname());
        SciIntellPatent.setStatus(3); // 默认状态为1，必要时可以改为常量
        return SciIntellPatent;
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
        // 创建 SciIntellPatentQuery 对象
        SciIntellPatentQuery query = new SciIntellPatentQuery();
        ModelMapper modelMapper = new ModelMapper();
        // 将 queryMap 中的字段自动映射到 SciIntellPatentQuery 对象
        modelMapper.map(queryMap, query);
        List<SciIntellPatent> vos = this.baseMapper.queryPage(null,query);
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




