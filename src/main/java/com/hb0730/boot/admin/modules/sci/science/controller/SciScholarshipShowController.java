package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciScholarshipShow;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciScholarshipShowQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciScholarshipShowService;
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
@RequestMapping("/sci/sch/show")
@RequiredArgsConstructor
public class SciScholarshipShowController {
    private final SciScholarshipShowService sciScholarshipShowService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciScholarshipShow>> queryPage(HttpServletRequest request, @Parameter SciScholarshipShowQuery query) {
        BasePage<SciScholarshipShow> res = this.sciScholarshipShowService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciScholarshipShow> save(HttpServletRequest request, @Validated @RequestBody SciScholarshipShow SciScholarshipShow) {
        return this.sciScholarshipShowService.saveShow(SciScholarshipShow);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciScholarshipShow> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciScholarshipShow SciScholarshipShow) {
        return this.sciScholarshipShowService.updateById(id, SciScholarshipShow);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciScholarshipShowService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciScholarshipShowService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciScholarshipShowQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciScholarshipShowService.exportData(response, sciExportBo);
    }
}
