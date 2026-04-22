package com.hb0730.boot.admin.modules.sci.monitor.model.bo;

import lombok.Data;
import lombok.ToString;

import java.util.Map;

@Data
@ToString
public class SciExportBo {
    // query 字段的类型是泛型 T
    private Map<String, String> query;

    // values 字段是 Map<String, String>
    private Map<String, String> values;
}
