package com.hb0730.boot.admin.modules.sci.monitor.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.modules.sci.monitor.mapper.SciActUserinfoMapper;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciActUserinfo;
import com.hb0730.boot.admin.modules.sci.monitor.model.query.SciActUserinfoTree;
import javax.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SciActUserinfoService extends BaseServiceImpl<SciActUserinfoMapper, SciActUserinfo> {

    public Optional<List<SciActUserinfo>> listAccount(String type) {
        LambdaQueryWrapper<SciActUserinfo> queryWrapper = Wrappers.lambdaQuery(SciActUserinfo.class);
        queryWrapper.orderByAsc(SciActUserinfo::getRank);
        // 判断 type 是否非空
        if (StrUtil.isNotBlank(type)) {
            System.out.println("listAccount type: " + type);  // 调试日志，打印 type
            // 如果 type 非空，添加查询条件和排序
            queryWrapper.eq(SciActUserinfo::getType, type);  // 根据 rank 字段升序排序
        } else {
            System.out.println("listAccount type is blank");
        }

        return Optional.ofNullable(this.list(queryWrapper));
    }

    public List<SciActUserinfoTree> buildTree(@Nonnull List<SciActUserinfo> accounts) {
        List<SciActUserinfoTree> accountTrees = BeanUtil.copyToList(accounts, SciActUserinfoTree.class);
        List<SciActUserinfoTree> trees = new ArrayList<>();
        Set<String> ids = new HashSet<>();
        for (SciActUserinfoTree accountTree : accountTrees) {
            if (StrUtil.isBlank(accountTree.getParentId())) {
                trees.add(accountTree);
            }
            for (SciActUserinfoTree tree : accountTrees) {
                if (accountTree.getId().equals(tree.getParentId())) {
                    if (accountTree.getChildren() == null) {
                        accountTree.setChildren(new ArrayList<>());
                    }
                    accountTree.getChildren().add(tree);
                    ids.add(tree.getId());
                }
            }
        }
        if (trees.size() == 0) {
            trees = accountTrees.stream().filter(s -> !ids.contains(s.getId())).collect(Collectors.toList());
        }
        return trees;
    }
}
