package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciHoriFinish;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciHoriFinishQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciHoriFinishService;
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
@RequestMapping("/sci/hor/fin")
@Tag(name = "科研：学术活动：学术交流")
@RequiredArgsConstructor
public class SciHoriFinishController {
    private final SciHoriFinishService sciHoriFinishService;
    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciHoriFinish>> queryPage(HttpServletRequest request, @Parameter SciHoriFinishQuery query) {
        BasePage<SciHoriFinish> res = this.sciHoriFinishService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciHoriFinish> save(HttpServletRequest request, @Validated @RequestBody SciHoriFinish SciHoriFinish) {
        return this.sciHoriFinishService.saveFinish(SciHoriFinish);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciHoriFinish> update(HttpServletRequest request, @PathVariable String id,
                                            @Validated @RequestBody SciHoriFinish SciHoriFinish) {
        return this.sciHoriFinishService.updateById(id, SciHoriFinish);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量审核")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciHoriFinishService.updateByIds(status,ids);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciHoriFinishService.deleteByIds(ids);
    }
    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciHoriFinishQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null)this.sciHoriFinishService.exportData(response, sciExportBo);
    }
}
