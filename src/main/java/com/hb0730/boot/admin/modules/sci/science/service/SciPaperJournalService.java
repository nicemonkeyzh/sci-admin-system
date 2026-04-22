package com.hb0730.boot.admin.modules.sci.science.service;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.service.SciMessageService;
import com.hb0730.boot.admin.modules.sci.monitor.util.ExportFileUtil;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciMessage;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciPaperJournal;
import com.hb0730.boot.admin.modules.sci.science.mapper.SciPaperJournalMapper;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperJournalQuery;
import com.hb0730.boot.admin.security.model.UserInfo;
import com.hb0730.boot.admin.security.util.SecurityUtil;
import javax.servlet.http.HttpServletResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.*;

/**
* @author 31673
* @description 针对表【sci_paper_journal(科研期刊论文表)】的数据库操作Service实现
* @createDate 2024-10-24 12:39:19
*/
@Service
public class SciPaperJournalService extends BaseServiceImpl<SciPaperJournalMapper, SciPaperJournal> {
    @Autowired
    private SciMessageService sciMessageService;
    public BasePage<SciPaperJournal> queryPage(SciPaperJournalQuery query) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        List<String> roles = userInfo.getRoles();
        List<String> permissions = userInfo.getPermissions();
        List<Integer> statusList = query.getStatus() == null ? new ArrayList<>() : new ArrayList<>(query.getStatus());
        if (!roles.contains("admin")) {
            if (permissions.contains("sci:paper:journal:query:dep_head")) {
                if (statusList.isEmpty()) {
                    statusList.add(3);
                    statusList.add(1);
                    statusList.add(5);
                }else{
                    statusList.retainAll(Arrays.asList(3, 1, 5));
                }
                query.setDepartment(userInfo.getDepartment());
            } else if (permissions.contains("sci:paper:journal:query:sch_head")) {
                if (statusList.isEmpty()) {
                    statusList.add(2);
                    statusList.add(4);
                    statusList.add(5);
                }else{
                    statusList.retainAll(Arrays.asList(2, 4, 5));
                }
            }else if (permissions.contains("sci:paper:journal:query:reviewer")) {
                statusList.retainAll(Collections.singletonList(5));
            } else if (permissions.contains("sci:paper:journal:query:user")) {
                query.setUsername(userInfo.getUsername());
            } else  return new BasePage<>();
        }
        Page<SciPaperJournal> page = new Page<>(query.getCurrent(), query.getSize());
        query.setStatus(statusList);
        List<SciPaperJournal> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }
    public R<SciPaperJournal> updateById(String id, SciPaperJournal sciPaperJournal) {
        SciMessage sciMessage = new SciMessage();
        SciPaperJournal sciPaperJournal0 = getById(id);
        if (null == sciPaperJournal0) {
            return R.NG("用户不存在");
        }
        if(sciPaperJournal0.getStatus() == 5){
            List<String> sciIds = new ArrayList<>();
            sciIds.add(id);
            sciMessageService.deleteBySciIds(sciIds);
            sciMessage.setStatus(4);
            sciMessage.setType("PaperJour");
            sciMessage.setSciId(id);
            sciMessage.setUsername(sciPaperJournal.getUsername());
            sciMessage.setDepartment(sciPaperJournal.getDepartment());
            sciPaperJournal.setStatus(4);
            sciMessageService.saveMessage(sciMessage);
        }else {
            sciPaperJournal.setStatus(null);
        }
        updateById(sciPaperJournal);
        return R.OK(sciPaperJournal);
    }
    @Transactional(rollbackFor = Exception.class)
    public R<SciPaperJournal> saveJournal(SciPaperJournal sciPaperJournal) {
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        // 使用工厂方法构建SciPaperJournal对象
        SciPaperJournal journal = buildJournal(sciPaperJournal, userInfo);
        super.save(journal);
        return R.OK(journal);
    }

    public R<String> deleteByIds(List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return R.NG("参数不能为空");
        }
        removeByIds(ids);
        return R.OK();
    }
    private SciPaperJournal buildJournal(SciPaperJournal sciPaperJournal, UserInfo userInfo) {
        sciPaperJournal.setDepartment(userInfo.getDepartment());
        sciPaperJournal.setUsername(userInfo.getUsername());
        sciPaperJournal.setNickname(userInfo.getNickname());
        sciPaperJournal.setStatus(3); // 默认状态为1，必要时可以改为常量
        return sciPaperJournal;
    }

    public void exportData(HttpServletResponse response, SciExportBo sciExportBo) {
        // 获取 query 字段，它是一个 Map<String, String>
        Map<String, String> queryMap = sciExportBo.getQuery();
        // 创建 SciPaperJournalQuery 对象
        SciPaperJournalQuery query = new SciPaperJournalQuery();
        ModelMapper modelMapper = new ModelMapper();
        // 将 queryMap 中的字段自动映射到 SciPaperJournalQuery 对象
        modelMapper.map(queryMap, query);
        List<SciPaperJournal> vos = this.baseMapper.queryPage(null,query);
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




