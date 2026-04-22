package com.hb0730.boot.admin.security.handler;

import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.servlet.ServletUtil;  // ✅ 替换 JakartaServletUtil 为 ServletUtil
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.base.util.JsonUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * token 权限不足
 * <p>
 * 当用户在没有授权的情况下访问受保护的 REST 资源时，将调用此方法返回 403 Forbidden 响应
 *
 * @author <a href="mailto:huangbing0730@gmail.com">hb0730</a>
 * @date 2023/2/3
 */
@Component
public class TokenAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        // 403 Forbidden 错误码
        int code = HttpStatus.FORBIDDEN.value();
        String msg = StrUtil.format("请求访问: {} ,没有访问权限!", request.getRequestURI());

        // 生成 JSON 响应
        String json = JsonUtil.DEFAULT.toJson(R.NG(code, msg));

        // ✅ 确保 response 正确设置
        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        // ✅ 使用 ServletUtil 写入响应
        ServletUtil.write(response, json, MediaType.APPLICATION_JSON_VALUE);
    }
}
