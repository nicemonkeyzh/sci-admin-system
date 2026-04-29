package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciAcademicCommunicate;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciAcademicCommunicateQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciAcademicCommunicateService;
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
@RequestMapping("/sci/aca/com")
@Tag(name = "科研：学术活动：学术交流")
@RequiredArgsConstructor
public class SciAcademicCommunicateController {
    private final SciAcademicCommunicateService sciAcademicCommunicateService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    @PreAuthorize("hasAuthority('sci:aca:des:query')")
    public R<BasePage<SciAcademicCommunicate>> queryPage(HttpServletRequest request, @Parameter SciAcademicCommunicateQuery query) {
        BasePage<SciAcademicCommunicate> res = this.sciAcademicCommunicateService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciAcademicCommunicate> save(HttpServletRequest request, @Validated @RequestBody SciAcademicCommunicate SciAcademicCommunicate) {
        return this.sciAcademicCommunicateService.saveCommunicate(SciAcademicCommunicate);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciAcademicCommunicate> update(HttpServletRequest request, @PathVariable String id,
                                        @Validated @RequestBody SciAcademicCommunicate SciAcademicCommunicate) {
        return this.sciAcademicCommunicateService.updateById(id, SciAcademicCommunicate);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciAcademicCommunicateService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciAcademicCommunicateService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciAcademicCommunicateQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciAcademicCommunicateService.exportData(response, sciExportBo);
    }
}
