package com.hb0730.boot.admin.modules.sci.monitor.model.bo;

import lombok.Data;
import lombok.ToString;
import org.apache.poi.ss.formula.functions.T;

import java.util.Map;

@Data
@ToString
public class SciExportBo<T> {
    /**
     * 查询条件
     */
    private T query;

    /**
     * 导出字段
     */
    private Map<String, String> values;
}
