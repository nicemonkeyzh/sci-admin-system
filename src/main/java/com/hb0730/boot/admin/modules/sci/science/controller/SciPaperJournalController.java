package com.hb0730.boot.admin.modules.sci.science.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciPaperJournal;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperConferenceQuery;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperJournalQuery;
import com.hb0730.boot.admin.modules.sci.science.service.SciPaperJournalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sci/paper/journal")
@Tag(name = "科研：论文管理：期刊论文")
@RequiredArgsConstructor
public class SciPaperJournalController {
    private final SciPaperJournalService sciPaperJournalService;

    @GetMapping("/query/page")
    @Operation(summary = "分页查询")
    public R<BasePage<SciPaperJournal>> queryPage(HttpServletRequest request, @Parameter SciPaperJournalQuery query) {
        BasePage<SciPaperJournal> res = this.sciPaperJournalService.queryPage(query);
        return R.OK(res);
    }

    @PostMapping("/save")
    @Operation(summary = "保存")
    public R<SciPaperJournal> save(HttpServletRequest request, @Validated @RequestBody SciPaperJournal sciPaperJournal) {
        return this.sciPaperJournalService.saveJournal(sciPaperJournal);
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "修改")
    public R<SciPaperJournal> update(HttpServletRequest request, @PathVariable String id,
                                        @Validated @RequestBody SciPaperJournal sciPaperJournal) {
        return this.sciPaperJournalService.updateById(id, sciPaperJournal);
    }

    @PutMapping("/updateByIds/{status}")
    @Operation(summary = "批量修改")
    public R<String> updateByIds(HttpServletRequest request, @PathVariable Integer status,
                                 @Validated @RequestBody List<String> ids) {
        return sciPaperJournalService.updateByIds(status,ids);
    }
    @DeleteMapping("/delete")
    @Operation(summary = "删除")
    public R<String> delete(HttpServletRequest request, @Validated @RequestBody List<String> ids) {
        if (null == ids || ids.isEmpty()) {
            return R.NG("删除失败，缺少参数");
        }
        return this.sciPaperJournalService.deleteByIds(ids);
    }

    @PostMapping(value = "/exportData")
    public void exportData(HttpServletResponse response , @Validated @RequestBody SciExportBo<SciPaperJournalQuery> sciExportBo) {
        if(sciExportBo.getQuery()!=null) this.sciPaperJournalService.exportData(response, sciExportBo);
    }
}
