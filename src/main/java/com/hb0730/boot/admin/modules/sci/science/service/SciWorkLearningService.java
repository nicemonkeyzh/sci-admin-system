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
import com.hb0730.boot.admin.modules.sci.science.mapper.SciWorkLearningMapper;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciWorkLearning;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciWorkLearning;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciWorkLearningQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciWorkLearningQuery;
import com.hb0730.boot.admin.security.model.UserInfo;
import com.hb0730.boot.admin.security.util.SecurityUtil;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
* @author 31673
* @description 针对表【sci_work(科研学术著作表)】的数据库操作Service实现
* @createDate 2024-10-24 12:39:19
*/
@Slf4j
@Service
public class SciWorkLearningService extends BaseServiceImpl<SciWorkLearningMapper, SciWorkLearning> {
    @Autowired
    private SciMessageService sciMessageService;

    public BasePage<SciWorkLearning> queryPage(SciWorkLearningQuery query) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        List<String> permissions = userInfo.getPermissions();
        List<Integer> statusList = query.getStatus() == null ? new ArrayList<>() : new ArrayList<>(query.getStatus());
        if (!roles.contains("admin")) {
            if (permissions.contains("sci:work:learn:query:dep_head")) {
                if (statusList.isEmpty()) {
                    statusList.add(3);
                    statusList.add(1);
                    statusList.add(5);
                }else{
                    statusList.retainAll(Arrays.asList(3, 1, 5));
                }
                query.setDepartment(userInfo.getDepartment());
            } else if (permissions.contains("sci:work:learn:query:sch_head")) {
                if (statusList.isEmpty()) {
                    statusList.add(2);
                    statusList.add(4);
                    statusList.add(5);
                }else{
                    statusList.retainAll(Arrays.asList(2, 4, 5));
                }
            }else if (permissions.contains("sci:work:learn:query:reviewer")) {
                statusList.retainAll(Collections.singletonList(5));
            } else if (permissions.contains("sci:work:learn:query:user")) {
                query.setUsername(userInfo.getUsername());
            } else  return new BasePage<>();
        }
        System.out.println("111111");
        System.out.println(query);
        Page<SciWorkLearning> page = new Page<>(query.getCurrent(), query.getSize());
        query.setStatus(statusList);
        List<SciWorkLearning> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }

    public R<SciWorkLearning> updateById(String id, SciWorkLearning sciWorkLearning) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        SciMessage sciMessage = new SciMessage();
        SciWorkLearning SciWorkLearning0 = getById(id);
        if (null == SciWorkLearning0) {
            return R.NG("不存在");
        }
        if (!roles.contains("admin")) {
            if(SciWorkLearning0.getStatus() == 5 ){
                List<String> sciIds = new ArrayList<>();
                sciIds.add(id);
                sciMessageService.deleteBySciIds(sciIds);
                sciMessage.setStatus(4);
                sciMessage.setType("WorkLearn");
                sciMessage.setSciId(id);
                sciMessage.setUsername(sciWorkLearning.getUsername());
                sciMessage.setDepartment(sciWorkLearning.getDepartment());
                sciWorkLearning.setStatus(4);
                sciMessageService.saveMessage(sciMessage);
            }else {
                sciWorkLearning.setStatus(null);
            }
        }
        updateById(sciWorkLearning);
        return R.OK(sciWorkLearning);
    }


    @Transactional(rollbackFor = Exception.class)
    public R<SciWorkLearning> saveLearning(SciWorkLearning sciWorkLearning) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        SciWorkLearning workLearning = buildWorklearning(sciWorkLearning, userInfo);
        super.save(workLearning);
        return R.OK(workLearning);
    }
    private SciWorkLearning buildWorklearning(SciWorkLearning sciWorkLearning, UserInfo userInfo) {
        sciWorkLearning.setDepartment(userInfo.getDepartment());
        sciWorkLearning.setUsername(userInfo.getUsername());
        sciWorkLearning.setNickname(userInfo.getNickname());
        sciWorkLearning.setStatus(3); // 默认状态为1，必要时可以改为常量
        return sciWorkLearning;
    }
    public R<String> deleteByIds(List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return R.NG("参数不能为空");
        }
        removeByIds(ids);
        sciMessageService.deleteBySciIds(ids);
        return R.OK();
    }
    public R<String> updateByIds(Integer status, List<String> ids) {
        sciMessageService.updateByIds(status,ids);
        this.baseMapper.updateByIds(status, ids);
        return R.OK("审批成功");
    }

    public void exportData(HttpServletResponse response, SciExportBo sciExportBo) {
        // 获取 query 字段，它是一个 Map<String, String>
        Map<String, String> queryMap = sciExportBo.getQuery();
        // 创建 SciWorkLearningQuery 对象
        SciWorkLearningQuery query = new SciWorkLearningQuery();
        ModelMapper modelMapper = new ModelMapper();
        // 将 queryMap 中的字段自动映射到 SciWorkLearningQuery 对象
        modelMapper.map(queryMap, query);
        List<SciWorkLearning> vos = this.baseMapper.queryPage(null,query);
        try {
            // 调用工具类导出数据
            ExportFileUtil.exportData(response,sciExportBo.getValues(), vos);
        } catch (IOException e) {
            // 处理异常
            e.printStackTrace();
        }
    }
}




