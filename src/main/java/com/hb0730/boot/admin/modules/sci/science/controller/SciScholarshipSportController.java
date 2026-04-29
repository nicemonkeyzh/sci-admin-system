package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciScholarshipSport;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciScholarshipSportQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciScholarshipSportService;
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
@RequestMapping("/sci/sch/sport")
@RequiredArgsConstructor
public class SciScholarshipSportController {
    private final SciScholarshipSportService sciScholarshipSportService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciScholarshipSport>> queryPage(HttpServletRequest request, @Parameter SciScholarshipSportQuery query) {
        BasePage<SciScholarshipSport> res = this.sciScholarshipSportService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciScholarshipSport> save(HttpServletRequest request, @Validated @RequestBody SciScholarshipSport SciScholarshipSport) {
        return this.sciScholarshipSportService.saveSport(SciScholarshipSport);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciScholarshipSport> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciScholarshipSport SciScholarshipSport) {
        return this.sciScholarshipSportService.updateById(id, SciScholarshipSport);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciScholarshipSportService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciScholarshipSportService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciScholarshipSportQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciScholarshipSportService.exportData(response, sciExportBo);
    }
}
