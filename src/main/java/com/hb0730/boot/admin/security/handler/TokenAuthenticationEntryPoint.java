package com.hb0730.boot.admin.security.handler;

import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.servlet.ServletUtil;  // ✅ 替换 JakartaServletUtil 为 ServletUtil
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.base.util.JsonUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 认证失败处理
 * <p>
 * 当用户未认证访问系统资源时，将返回 401 Unauthorized
 *
 * @author <a href="mailto:huangbing0730@gmail.com">hb0730</a>
 * @date 2023/2/3
 */
@Component
public class TokenAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        // 401 Unauthorized 错误码
        int code = HttpStatus.UNAUTHORIZED.value();
        String msg = StrUtil.format("请求访问: {}，认证失败，无法访问系统资源", request.getRequestURI());

        // 生成 JSON 响应
        String json = JsonUtil.DEFAULT.toJson(R.NG(code, msg));

        // ✅ 设置 HTTP 状态码
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        // ✅ 使用 ServletUtil 写入响应
        ServletUtil.write(response, json, MediaType.APPLICATION_JSON_VALUE);
    }
}
