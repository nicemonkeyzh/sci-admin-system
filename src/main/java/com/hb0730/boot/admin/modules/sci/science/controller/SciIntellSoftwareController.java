package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellSoftware;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellSoftwareQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciIntellSoftwareService;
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
@RequestMapping("/sci/int/soft")
@RequiredArgsConstructor
public class SciIntellSoftwareController {
    private final SciIntellSoftwareService sciIntellSoftwareService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciIntellSoftware>> queryPage(HttpServletRequest request, @Parameter SciIntellSoftwareQuery query) {
        BasePage<SciIntellSoftware> res = this.sciIntellSoftwareService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciIntellSoftware> save(HttpServletRequest request, @Validated @RequestBody SciIntellSoftware SciIntellSoftware) {
        return this.sciIntellSoftwareService.saveSoftware(SciIntellSoftware);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciIntellSoftware> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciIntellSoftware SciIntellSoftware) {
        return this.sciIntellSoftwareService.updateById(id, SciIntellSoftware);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciIntellSoftwareService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciIntellSoftwareService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciIntellSoftwareQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciIntellSoftwareService.exportData(response, sciExportBo);
    }
}
