package com.hb0730.boot.admin.modules.sys.system.event;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.hb0730.boot.admin.modules.sys.system.model.dto.SysUserImportExcelDTO;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class SysUserImportListener extends AnalysisEventListener<SysUserImportExcelDTO> {

    private final List<SysUserImportExcelDTO> dataList = new ArrayList<>();

    @Override
    public void invoke(SysUserImportExcelDTO data, AnalysisContext context) {
        dataList.add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // nothing
    }
}
