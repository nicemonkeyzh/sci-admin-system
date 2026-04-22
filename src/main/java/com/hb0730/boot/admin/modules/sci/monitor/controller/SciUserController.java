package com.hb0730.boot.admin.modules.sci.monitor.controller;

import cn.hutool.core.util.StrUtil;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.modules.sys.system.model.entity.SysUser;
import com.hb0730.boot.admin.modules.sys.system.model.vo.RestPasswdVO;
import com.hb0730.boot.admin.modules.sys.system.model.vo.UserVO;
import com.hb0730.boot.admin.modules.sys.system.service.SysUserService;
import com.hb0730.boot.admin.security.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import javax.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/sci/user")
@RequiredArgsConstructor
public class SciUserController {
    private final SysUserService sysUserService;

    @GetMapping
    public R<SysUser> getSelfInfo(HttpServletRequest request) {
        return this.sysUserService.getSelfInfo();
    }

    @PutMapping("/reset/password")
    @Operation(summary = "修改密码")
    public R<String> changePasswd(HttpServletRequest request,
                                   @Validated @RequestBody RestPasswdVO vo) {
        if (StrUtil.isBlank(vo.getNewPassword())) {
            return R.NG("新密码不能为空");
        }
        if (!vo.getNewPassword().equals(vo.getConfirmPassword())) {
            return R.NG("两次密码不一致");
        }
        String username = SecurityUtil.getCurrentUsername();
        return this.sysUserService.resetPassword(username, vo.getConfirmPassword());
    }

    @PutMapping("/update/{username}")
    @Operation(summary = "修改")
    public R<String> update(HttpServletRequest request,
                            @Validated @RequestBody SysUser user) {
        user.setPassword(null);
        user.setUsername(null);
        user.setModified(LocalDateTime.now());
        user.setModifiedBy(SecurityUtil.getCurrentUsername());
        String username = SecurityUtil.getCurrentUsername();
        return this.sysUserService.updateByName(username, user);
    }

}
