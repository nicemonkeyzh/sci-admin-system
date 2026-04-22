package com.hb0730.boot.admin.modules.sys.system.model.dto;

import lombok.Data;

@Data
public class SysUserImportFailItemDTO {

    /**
     * Excel行号
     */
    private Integer rowNum;

    /**
     * 帐号
     */
    private String username;

    /**
     * 姓名
     */
    private String nickname;

    /**
     * 错误信息
     */
    private String message;
}
