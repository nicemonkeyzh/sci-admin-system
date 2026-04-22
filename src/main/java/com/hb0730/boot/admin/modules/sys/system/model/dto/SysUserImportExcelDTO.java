package com.hb0730.boot.admin.modules.sys.system.model.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class SysUserImportExcelDTO {

    @ExcelProperty("*院系部门")
    private String department;

    @ExcelProperty("*帐号")
    private String username;

    @ExcelProperty("*姓名")
    private String nickname;

    @ExcelProperty("性别")
    private String sex;

    @ExcelProperty("身份证号")
    private String idnumber;

    @ExcelProperty("手机号")
    private String phone;

    @ExcelProperty("专业")
    private String major;

    @ExcelProperty("职称")
    private String jobtitle;

    @ExcelProperty("学位")
    private String degree;

    @ExcelProperty("毕业院校")
    private String graduate;

    @ExcelProperty("民族")
    private String nation;

    @ExcelProperty("邮箱")
    private String email;
}
