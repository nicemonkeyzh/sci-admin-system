package com.hb0730.boot.admin.modules.sys.system.model.query;

import com.hb0730.boot.admin.data.domain.BasePageQuery;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 用户查询参数
 *
 * @author <a href="mailto:huangbing0730@gmail">hb0730</a>
 * @date 2023/6/8
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString
public class UserQuery extends BasePageQuery {
    /**
     * 所属机构
     */
    /**
     * 用户名
     */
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
     * 学位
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
