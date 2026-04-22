package com.hb0730.boot.admin;

import com.hb0730.boot.admin.base.BootAdminApp;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * @author <a href="mailto:huangbing0730@gmail">hb0730</a>
 * @date 2023/1/11
 */
@SpringBootApplication
@MapperScan("com.hb0730.boot.admin.modules.**.mapper")
@EnableAsync
public class BootAdminApplication extends BootAdminApp {
    public static void main(String[] args) {
        bootstrap(BootAdminApplication.class, args);
    }

    @Override
    protected void doSomethingAfterBooted() {

    }
}