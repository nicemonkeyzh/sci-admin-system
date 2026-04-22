package com.hb0730.boot.admin.modules.sci.monitor;

import com.hb0730.boot.admin.base.BootAdminApp;
import com.hb0730.boot.admin.modules.sys.system.model.entity.SysUser;
import com.hb0730.boot.admin.modules.sys.system.service.SysUserService;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class test {
    public static void main(String[] args) {
        // 1. 启动 Spring Boot 容器
        ApplicationContext context = SpringApplication.run(BootAdminApp.class, args);

        // 2. 获取 SysUserService Bean
        SysUserService sysUserService = context.getBean(SysUserService.class);

        // 3. 调用查询方法
    }
}
