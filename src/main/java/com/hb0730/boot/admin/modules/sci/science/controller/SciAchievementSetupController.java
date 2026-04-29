package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAchievementSetup;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAchievementSetupQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciAchievementSetupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/sci/ach/set")
@Tag(name = "科研：学术活动：学术交流")
@RequiredArgsConstructor
public class SciAchievementSetupController {
    private final SciAchievementSetupService sciAchievementSetupService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    @PreAuthorize("hasAuthority('sci:ach:set:query')")
    public R<BasePage<SciAchievementSetup>> queryPage(HttpServletRequest request, @Parameter SciAchievementSetupQuery query) {
        BasePage<SciAchievementSetup> res = this.sciAchievementSetupService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciAchievementSetup> save(HttpServletRequest request, @Validated @RequestBody SciAchievementSetup SciAchievementSetup) {
        return this.sciAchievementSetupService.saveSetup(SciAchievementSetup);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciAchievementSetup> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciAchievementSetup SciAchievementSetup) {
        return this.sciAchievementSetupService.updateById(id, SciAchievementSetup);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciAchievementSetupService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciAchievementSetupService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciAchievementSetupQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciAchievementSetupService.exportData(response, sciExportBo);
    }
}