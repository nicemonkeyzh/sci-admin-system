package com.hb0730.boot.admin.modules.sci.monitor.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Map;

//@TableName(value ="sci_paper_conference")
@Data
@ToString
public class SciExportData implements Serializable {

    private String path;
    private Map<String, String> values;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;
    private String timeType;
}
