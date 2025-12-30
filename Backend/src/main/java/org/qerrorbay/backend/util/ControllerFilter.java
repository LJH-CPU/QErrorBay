package org.qerrorbay.backend.util;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.util.JwtUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.IOException;

@Slf4j
@Component
@WebFilter(urlPatterns = "/*")
public class ControllerFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("Filter拦截器已经打开");
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        /* ===== 0. 必须最先放行 CORS 预检 ===== */
        if ("OPTIONS".equals(request.getMethod())) {
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Allow-Methods", "*");
            response.setHeader("Access-Control-Allow-Headers", "*");
            response.setStatus(HttpServletResponse.SC_NO_CONTENT); // 204
            return;
        }

        String url = request.getRequestURL().toString();

        /* ===== 1. 白名单 ===== */
        if (url.contains("login") || url.contains("register") || url.contains("health")) {
            log.info("白名单放行: {}", url);
            chain.doFilter(request, response);
            return;
        }

        /* ===== 2. JWT 校验 ===== */
        String jwt = request.getHeader("Authorization");
        log.info("获取到jwt令牌: {}", jwt);
        if (!StringUtils.hasLength(jwt)) {
            log.info("jwt为空,返回401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        try {
            JwtUtils.parseJWT(jwt);
        } catch (Exception e) {
            log.info("解析令牌失败,返回401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        log.info("令牌合法,放行");
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        log.info("destroy ... ");
    }
}