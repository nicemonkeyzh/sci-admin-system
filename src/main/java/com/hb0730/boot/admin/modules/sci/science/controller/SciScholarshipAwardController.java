package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciScholarshipAward;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciScholarshipAwardQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciScholarshipAwardService;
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
@RequestMapping("/sci/sch/award")
@RequiredArgsConstructor
public class SciScholarshipAwardController {
    private final SciScholarshipAwardService sciScholarshipAwardService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciScholarshipAward>> queryPage(HttpServletRequest request, @Parameter SciScholarshipAwardQuery query) {
        BasePage<SciScholarshipAward> res = this.sciScholarshipAwardService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciScholarshipAward> save(HttpServletRequest request, @Validated @RequestBody SciScholarshipAward SciScholarshipAward) {
        return this.sciScholarshipAwardService.saveAward(SciScholarshipAward);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciScholarshipAward> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciScholarshipAward SciScholarshipAward) {
        return this.sciScholarshipAwardService.updateById(id, SciScholarshipAward);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciScholarshipAwardService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciScholarshipAwardService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciScholarshipAwardQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciScholarshipAwardService.exportData(response, sciExportBo);
    }
}
