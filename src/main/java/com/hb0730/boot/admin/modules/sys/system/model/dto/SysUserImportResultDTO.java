package com.hb0730.boot.admin.modules.sys.system.model.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class SysUserImportResultDTO {

    /**
     * 总数
     */
    private Integer total = 0;

    /**
     * 成功数
     */
    private Integer successCount = 0;

    /**
     * 失败数
     */
    private Integer failCount = 0;

    /**
     * 是否全部成功
     */
    private Boolean allSuccess = false;

    /**
     * 业务提示消息
     */
    private String message;

    /**
     * 失败明细
     */
    private List<SysUserImportFailItemDTO> failDetails = new ArrayList<>();
}

