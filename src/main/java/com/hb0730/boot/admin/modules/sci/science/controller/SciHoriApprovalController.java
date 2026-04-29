package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciHoriApproval;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciHoriApprovalQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciHoriApprovalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;


@RestController
@RequestMapping("/sci/hor/app")
@RequiredArgsConstructor
public class SciHoriApprovalController {
    private final SciHoriApprovalService sciHoriApprovalService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciHoriApproval>> queryPage(HttpServletRequest request, @Parameter SciHoriApprovalQuery query) {
        BasePage<SciHoriApproval> res = this.sciHoriApprovalService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciHoriApproval> save(HttpServletRequest request, @Validated @RequestBody SciHoriApproval SciHoriApproval) {
        return this.sciHoriApprovalService.saveApproval(SciHoriApproval);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciHoriApproval> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciHoriApproval SciHoriApproval) {
        return this.sciHoriApprovalService.updateById(id, SciHoriApproval);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciHoriApprovalService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciHoriApprovalService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciHoriApprovalQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciHoriApprovalService.exportData(response, sciExportBo);
    }
}
