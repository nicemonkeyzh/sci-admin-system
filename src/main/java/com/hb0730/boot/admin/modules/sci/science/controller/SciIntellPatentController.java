package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciIntellPatent;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciIntellPatentQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciIntellPatentService;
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
@RequestMapping("/sci/int/pat")
@RequiredArgsConstructor
public class SciIntellPatentController {
    private final SciIntellPatentService sciIntellPatentService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciIntellPatent>> queryPage(HttpServletRequest request, @Parameter SciIntellPatentQuery query) {
        BasePage<SciIntellPatent> res = this.sciIntellPatentService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciIntellPatent> save(HttpServletRequest request, @Validated @RequestBody SciIntellPatent SciIntellPatent) {
        return this.sciIntellPatentService.savePatent(SciIntellPatent);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciIntellPatent> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciIntellPatent SciIntellPatent) {
        return this.sciIntellPatentService.updateById(id, SciIntellPatent);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciIntellPatentService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciIntellPatentService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciIntellPatentQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciIntellPatentService.exportData(response, sciExportBo);
    }
}
