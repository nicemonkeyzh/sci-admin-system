package com.hb0730.boot.admin.modules.sci.monitor.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.modules.sci.monitor.model.bo.SciExportBo;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciSum;
import com.hb0730.boot.admin.modules.sci.monitor.service.SciSumService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sci/sum")
@RequiredArgsConstructor
public class SciSumController {
    private final SciSumService sciSumService;

    @GetMapping("/detail")
    @Operation(summary = "列表查询")
    public R<List<SciSum>> listDetail(
            @RequestParam(required = false) String year
    ) {
        // 校验年份必须是4位数字
        // 校验年份必须是4位数字
        if (StrUtil.isBlank(year) || !year.matches("\\d{4}")) {
            return R.NG("年份格式不合法，必须是4位数字");
        }
        List<SciSum> result = sciSumService.pageDetailByYear(year);
        return R.OK(result);
    }

    @GetMapping("/census")
    @Operation(summary = "列表查询")
    public R<List<SciSum>> listCensus(
            @RequestParam(required = false) String year
    ) {
        // 校验年份必须是4位数字
        // 校验年份必须是4位数字
        if (StrUtil.isBlank(year) || !year.matches("\\d{4}")) {
            return R.NG("年份格式不合法，必须是4位数字");
        }
        List<SciSum> result = sciSumService.pageCensusByYear(year);
        return R.OK(result);
    }

    @PostMapping(value = "/exportDetail")
    public void exportDetail(@RequestBody Map<String, String> params, HttpServletResponse response) {
        String year = params.get("year");
        if (year == null || !year.matches("\\d{4}")) {
            return;
        }
        this.sciSumService.exportDetail( response, year);
    }

    @PostMapping(value = "/exportCensus")
    public void exportCensus(@RequestBody Map<String, String> params, HttpServletResponse response) {
        String year = params.get("year");
        if (year == null || !year.matches("\\d{4}")) {
            return;
        }
        this.sciSumService.exportCensus( response, year);
    }
}
