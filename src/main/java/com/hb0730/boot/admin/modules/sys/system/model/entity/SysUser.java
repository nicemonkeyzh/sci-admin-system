package com.hb0730.boot.admin.modules.sys.system.model.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hb0730.boot.admin.data.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 用户表
 *
 * @author <a href="mailto:huangbing0730@gmail">hb0730</a>
 * @date 2023/2/4
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString
@TableName("sys_user")
public class SysUser extends BaseEntity {
    /**
     * 工号
     */
    @ExcelProperty("*工号")
    private String username;
    /**
     * 用户密码
     */
    private String password;
    /**
     * 用户昵称
     */
    private String nickname;
    /**
     * 性别
     */
    private Integer sex;
    /**
     * 身份证号
     */
    private String idnumber;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 院系部门
     */
    private String department;
    /**
     * 专业
     */
    private String major;
    /**
     * 职称
     */
    private String jobtitle;
    /**
     * 最高学历
     */
    private String degree;
    /**
     * 民族
     */
    private String nation;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 毕业院校
     */
    private String graduate;
    /**
     * 是否启用
     */
    private Integer isEnabled;

}
