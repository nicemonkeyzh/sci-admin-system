package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAcademicDesignation;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAcademicDesignationQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciAcademicDesignationService;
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
@RequestMapping("/sci/aca/des")
@Tag(name = "科研：学术活动：学术交流")
@RequiredArgsConstructor
public class SciAcademicDesignationController {
    private final SciAcademicDesignationService sciAcademicDesignationService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    @PreAuthorize("hasAuthority('sci:aca:des:query')")
    public R<BasePage<SciAcademicDesignation>> queryPage(HttpServletRequest request, @Parameter SciAcademicDesignationQuery query) {
        BasePage<SciAcademicDesignation> res = this.sciAcademicDesignationService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciAcademicDesignation> save(HttpServletRequest request, @Validated @RequestBody SciAcademicDesignation SciAcademicDesignation) {
        return this.sciAcademicDesignationService.saveDesignation(SciAcademicDesignation);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciAcademicDesignation> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciAcademicDesignation SciAcademicDesignation) {
        return this.sciAcademicDesignationService.updateById(id, SciAcademicDesignation);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciAcademicDesignationService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciAcademicDesignationService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciAcademicDesignationQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciAcademicDesignationService.exportData(response, sciExportBo);
    }
}