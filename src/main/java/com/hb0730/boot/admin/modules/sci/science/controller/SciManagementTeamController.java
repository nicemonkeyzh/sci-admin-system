package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;

import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementTeam;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciManagementTeamQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciManagementTeamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;


@RestController
@RequestMapping("/sci/man/team")
@Tag(name = "科研：学术活动：学术交流")
@RequiredArgsConstructor
public class SciManagementTeamController {
    private final SciManagementTeamService sciManagementTeamService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciManagementTeam>> queryPage(HttpServletRequest request, @Parameter SciManagementTeamQuery query) {
        BasePage<SciManagementTeam> res = this.sciManagementTeamService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciManagementTeam> save(HttpServletRequest request, @Validated @RequestBody SciManagementTeam SciManagementTeam) {
        return this.sciManagementTeamService.saveTeam(SciManagementTeam);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciManagementTeam> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciManagementTeam SciManagementTeam) {
        return this.sciManagementTeamService.updateById(id, SciManagementTeam);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciManagementTeamService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciManagementTeamQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciManagementTeamService.exportData(response, sciExportBo);
    }
}
