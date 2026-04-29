package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciManagementPlatform;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciManagementPlatformQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciManagementPlatformService;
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
@RequestMapping("/sci/man/plat")
@Tag(name = "科研：学术活动：学术交流")
@RequiredArgsConstructor
public class SciManagementPlatformContoller {
    private final SciManagementPlatformService sciManagementPlatformService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciManagementPlatform>> queryPage(HttpServletRequest request, @Parameter SciManagementPlatformQuery query) {
        BasePage<SciManagementPlatform> res = this.sciManagementPlatformService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciManagementPlatform> save(HttpServletRequest request, @Validated @RequestBody SciManagementPlatform SciManagementPlatform) {
        return this.sciManagementPlatformService.savePlatform(SciManagementPlatform);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciManagementPlatform> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciManagementPlatform SciManagementPlatform) {
        return this.sciManagementPlatformService.updateById(id, SciManagementPlatform);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciManagementPlatformService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciManagementPlatformQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciManagementPlatformService.exportData(response, sciExportBo);
    }
}
