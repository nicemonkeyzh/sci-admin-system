package com.hb0730.boot.admin.modules.sci.monitor.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciActUserinfo;
import com.hb0730.boot.admin.modules.sci.monitor.model.query.SciActUserinfoTree;
import com.hb0730.boot.admin.modules.sci.monitor.service.SciActUserinfoService;
import io.swagger.v3.oas.annotations.Operation;
import javax.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/sci/aui")
@RequiredArgsConstructor
public class SciActUserinfoController {

    private final SciActUserinfoService sciActUserinfoService;

    @GetMapping("/tree")
    @Operation(summary = "具体树")
    public R<List<SciActUserinfoTree>> treesAccount(HttpServletRequest request, @RequestParam String type) {
        Optional<List<SciActUserinfo>> accountOpt = sciActUserinfoService.listAccount(type);
        Optional<List<SciActUserinfoTree>> treeOpt = accountOpt
                .flatMap(e -> Optional.ofNullable(sciActUserinfoService.buildTree(e)));
        List<SciActUserinfoTree> tree = treeOpt.orElse(Collections.emptyList());
        return R.OK(tree);
    }

    @GetMapping("/treeAll")
    @Operation(summary = "全部树")
    public R<List<SciActUserinfoTree>> treesAccountAll() {
        Optional<List<SciActUserinfo>> accountOpt = sciActUserinfoService.listAccount(null);
        Optional<List<SciActUserinfoTree>> treeOpt = accountOpt
                .flatMap(e -> Optional.ofNullable(sciActUserinfoService.buildTree(e)));
        List<SciActUserinfoTree> tree = treeOpt.orElse(Collections.emptyList());
        return R.OK(tree);
    }

    @PostMapping("/save")
    @Operation(summary = "保存菜单与权限")
    @PreAuthorize("@permission.hashPermission('menu:save')")
    public R<String> save(@RequestBody SciActUserinfo sciAccount) {
        return sciActUserinfoService.save(sciAccount) ? R.OK("添加成功") : R.NG("保存失败");
    }

    @PutMapping("/update")
    @Operation(summary = "修改")
    public R<String> update(HttpServletRequest request,
                            @Validated @RequestBody SciActUserinfo sciAccount) {
        return sciActUserinfoService.updateById(sciAccount)? R.OK("更新成功") : R.NG("更新失败");
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody  String id) {
        return sciActUserinfoService.removeById(id)? R.OK("删除成功") : R.NG("删除失败");
    }
}
